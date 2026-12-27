package strategy;

import java.util.List;
import java.util.Random;
import game.*;

public class LevelKStrategy implements Strategy {
    private int level;
    private Random random = new Random();
    private static final int WILD_CARD_CHANCE = 20; // Wild card probability (%)

    public LevelKStrategy(int level) {
        this.level = level;
    }

    @Override
    public int chooseNumber(List<RoundResult> roundHistory, List<Player> alivePlayers) {
        double base = 50;

        for (int i = 0; i < level; i++) {
            base = base * 0.8;
        }

        int normalNumber = clamp((int) Math.round(base) + random.nextInt(11) - 5);

        // When in danger, sometimes play a wild card
        if (isInDanger(alivePlayers) && random.nextInt(100) < WILD_CARD_CHANCE) {
            return random.nextBoolean() ? 0 : 100;
        }

        return normalNumber;
    }

    // Check whether this bot is in danger
    private boolean isInDanger(List<Player> alivePlayers) {
        if (alivePlayers == null || alivePlayers.isEmpty()) return false;

        // Average lives
        double avgLives = 0;
        for (Player p : alivePlayers) {
            avgLives += p.getLives();
        }
        avgLives /= alivePlayers.size();

        // Find the bot using this strategy and compare lives
        for (Player p : alivePlayers) {
            if (p instanceof BotPlayer) {
                BotPlayer bot = (BotPlayer) p;
                if (bot.getStrategy() instanceof LevelKStrategy) {
                    LevelKStrategy s = (LevelKStrategy) bot.getStrategy();
                    if (s.level == this.level) {
                        return p.getLives() < avgLives; // true if below average
                    }
                }
            }
        }
        return false;
    }

    @Override
    public String getName() { return "Level-" + level + " Thinking"; }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }
}