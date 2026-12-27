package strategy;

import java.util.List;
import java.util.Random;
import game.*;

public class AdaptiveStrategy implements Strategy {
    private Random random = new Random();

    @Override
    public int chooseNumber(List<RoundResult> roundHistory, List<Player> alivePlayers) {
        if (roundHistory == null || roundHistory.isEmpty()) {
            return clamp(32 + random.nextInt(11) - 5);
        }

        double sum = 0;
        for (RoundResult r : roundHistory) {
            sum += r.getTargetNumber();
        }
        double avgTarget = sum / roundHistory.size();

        int number = (int) Math.round(avgTarget) + random.nextInt(7) - 3;
        return clamp(number);
    }

    @Override
    public String getName() { return "Adaptive"; }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }
}
