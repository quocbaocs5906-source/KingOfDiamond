package strategy;

import java.util.List;
import java.util.Random;
import game.*;

public class ContrarianStrategy implements Strategy {
    private Random random = new Random();
    private static final double DISCOUNT = 0.85; 

    @Override
    public int chooseNumber(List<RoundResult> roundHistory, List<Player> alivePlayers) {
        if (roundHistory == null || roundHistory.isEmpty()) {
            return clamp(32 + random.nextInt(11) - 5);
        }

        int fromIndex = Math.max(0, roundHistory.size() - 3);
        List<RoundResult> recentRounds = roundHistory.subList(fromIndex, roundHistory.size());

        double sum = 0;
        for (RoundResult r : recentRounds) {
            sum += r.getTargetNumber();
        }
        double recentAvgTarget = sum / recentRounds.size();

 
        int number = (int) Math.round(recentAvgTarget * DISCOUNT);
        number += random.nextInt(7) - 3; // vary by ±3
        return clamp(number);
    }

    @Override
    public String getName() { return "Contrarian"; }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }
}
