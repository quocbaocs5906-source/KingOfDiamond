package strategy;
import game.*;

import java.util.List;

public interface Strategy {
    int chooseNumber(List<RoundResult> roundHistory, List<Player> alivePlayers);
    String getName();
}
