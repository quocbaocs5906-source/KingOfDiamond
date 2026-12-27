package game;

public class HumanPlayer extends Player {

    public HumanPlayer(String name) {
        super(name);
    }

    @Override
    public int chooseNumber() {
        return chosenNumber; 
    }
}
