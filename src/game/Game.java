package game;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import strategy.Strategy;

public class Game {
    private List<Player> players;
    private List<RoundResult> roundHistory;
    private int currentRound;

    private static final int MAX_PLAYERS = 5;

    public Game() {
        players = new ArrayList<>();
        roundHistory = new ArrayList<>();
        currentRound = 0;
    }

    public boolean addPlayer(Player player) {
        if (players.size() >= MAX_PLAYERS) return false;
        players.add(player);
        return true;
    }

    public boolean addBot(String name, Strategy strategy) {
        if (players.size() >= MAX_PLAYERS) return false;
        players.add(new BotPlayer(name, strategy));
        return true;
    }

    public RoundResult playRound(int humanNumber) {
        currentRound++;

        // 1. Every player chooses a number
        Map<Player, Integer> chosenNumbers = new HashMap<>();
        for (Player p : players) {
            if (p instanceof HumanPlayer) {
                p.setChosenNumber(humanNumber);
            } else if (p instanceof BotPlayer) {
                ((BotPlayer) p).chooseNumber(roundHistory, players);
            }
            chosenNumbers.put(p, p.getChosenNumber());
        }

        // 2. Average and target (average * 0.8)
        double average = calculateAverage();
        double target = average * 0.8;

        // 3. Find the winner (null if every number is duplicated)
        Player winner = findWinner(target);

        // 4. Losers lose one life
        List<Player> losers = new ArrayList<>();
        List<Player> deadPlayers = new ArrayList<>();
        for (Player p : players) {
            if (p == winner) continue; // If winner is null, everyone is penalized
            losers.add(p);
            if (p.loseLife()) {
                deadPlayers.add(p);
            }
        }

        // 5. Remove eliminated players
        players.removeAll(deadPlayers);

        // 6. Save round history
        RoundResult result = new RoundResult(
            currentRound, average, target,
            winner, losers, deadPlayers,
            chosenNumbers, new ArrayList<>(players)
        );
        roundHistory.add(result);

        return result;
    }

    private double calculateAverage() {
        int sum = 0;
        for (Player p : players) sum += p.getChosenNumber();
        return (double) sum / players.size();
    }

    /**
     * Find the winner, applying the Duplicate Rule
     */
    private Player findWinner(double target) {
        // Step A: count how often each number was chosen
        Map<Integer, Integer> numberCounts = new HashMap<>();
        for (Player p : players) {
            int num = p.getChosenNumber();
            numberCounts.put(num, numberCounts.getOrDefault(num, 0) + 1);
        }

        Player winner = null;
        double minDiff = Double.MAX_VALUE;

        // Step B: find the unique number closest to the target
        for (Player p : players) {
            int num = p.getChosenNumber();
            
            // Numbers chosen two or more times are disqualified
            if (numberCounts.get(num) > 1) {
                continue; 
            }

            // Compare distance to the target
            double diff = Math.abs(num - target);
            if (diff < minDiff) {
                minDiff = diff;
                winner = p;
            }
        }
        
        // Return the winner, or null if every number is duplicated
        return winner;
    }

    public boolean isGameOver() { return players.size() <= 1; }

    public Player getChampion() {
        if (isGameOver() && !players.isEmpty()) return players.get(0);
        return null;
    }

    public List<Player> getAlivePlayers() { return players; }
    public List<RoundResult> getRoundHistory() { return roundHistory; }
    public int getCurrentRound() { return currentRound; }
}