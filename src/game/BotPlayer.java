package game;

import java.util.List;
import strategy.Strategy;
public class BotPlayer extends Player {
    private Strategy strategy;

    public BotPlayer(String name, Strategy strategy) {
        super(name);
        this.strategy = strategy;
    }

    @Override
    public int chooseNumber() {
        return chosenNumber;
    }

    public int chooseNumber(List<RoundResult> roundHistory, List<Player> alivePlayers) {
        chosenNumber = strategy.chooseNumber(roundHistory, alivePlayers);
        return chosenNumber;
    }

    public Strategy getStrategy() { return strategy; }
    public String getStrategyName() { return strategy.getName(); }
}