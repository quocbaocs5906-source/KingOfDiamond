package strategy;

import java.util.List;
import game.*;

public class NashStrategy implements Strategy {

    @Override
    public int chooseNumber(List<RoundResult> roundHistory, List<Player> alivePlayers) {
        return 0; // Pure theory: always choose 0
    }

    @Override
    public String getName() { return "Nash Equilibrium"; }
}
