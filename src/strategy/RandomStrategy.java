package strategy;

import java.util.List;
import java.util.Random;
import game.*;

public class RandomStrategy implements Strategy {
    private Random random = new Random();

    @Override
    public int chooseNumber(List<RoundResult> roundHistory, List<Player> alivePlayers) {
        return random.nextInt(101); // 0 - 100
    }

    @Override
    public String getName() { return "Random"; }
}
