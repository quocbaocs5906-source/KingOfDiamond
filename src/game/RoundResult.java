package game;

import java.util.List;
import java.util.Map;
import strategy.Strategy;

public class RoundResult {
    private int roundNumber;
    private double average;
    private double targetNumber;
    private Player winner;
    private List<Player> losers;
    private List<Player> deadPlayers;
    private Map<Player, Integer> chosenNumbers;
    private List<Player> remainingPlayers;

    public RoundResult(int roundNumber, double average, double targetNumber,
                       Player winner, List<Player> losers, List<Player> deadPlayers,
                       Map<Player, Integer> chosenNumbers, List<Player> remainingPlayers) {
        this.roundNumber = roundNumber;
        this.average = average;
        this.targetNumber = targetNumber;
        this.winner = winner;
        this.losers = losers;
        this.deadPlayers = deadPlayers;
        this.chosenNumbers = chosenNumbers;
        this.remainingPlayers = remainingPlayers;
    }

    public int getRoundNumber() { return roundNumber; }
    public double getAverage() { return average; }
    public double getTargetNumber() { return targetNumber; }
    
    
    public double getTarget() { return targetNumber; }

    public Player getWinner() { return winner; }
    public List<Player> getLosers() { return losers; }
    public List<Player> getDeadPlayers() { return deadPlayers; }
    public Map<Player, Integer> getChosenNumbers() { return chosenNumbers; }
    public List<Player> getRemainingPlayers() { return remainingPlayers; }
}