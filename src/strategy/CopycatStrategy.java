package strategy;

import java.util.List;
import java.util.Random;
import game.*;

public class CopycatStrategy implements Strategy {
    private Random random = new Random();

    @Override
    public int chooseNumber(List<RoundResult> roundHistory, List<Player> alivePlayers) {
        if (roundHistory == null || roundHistory.isEmpty()) {
            return clamp(32 + random.nextInt(11) - 5);
        }

        RoundResult lastRound = roundHistory.get(roundHistory.size() - 1);
        Player winner = lastRound.getWinner();

        int baseNumber;
        // Check whether the last round had a winner
        if (winner != null) {
            baseNumber = winner.getChosenNumber();
        } else {
            // No winner (all numbers duplicated): copy the target instead
            baseNumber = (int) lastRound.getTarget();
        }

        // Add small random noise (-2 to +2)
        int number = baseNumber + random.nextInt(5) - 2;
        return clamp(number);
    }

    @Override
    public String getName() { return "Copycat"; }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }
}