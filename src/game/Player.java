package game;

public abstract class Player {
    protected String name;
    protected int chosenNumber;
    protected boolean isAlive;
    protected int lives;

    private static final int MAX_LIVES = 10;

    public Player(String name) {
        this.name = name;
        this.isAlive = true;
        this.lives = MAX_LIVES;
    }

    public abstract int chooseNumber();

    public boolean loseLife() {
        if (!isAlive) return true;
        lives--;
        if (lives <= 0) {
            lives = 0;
            isAlive = false;
            return true;
        }
        return false;
    }

    public String getName() { return name; }
    public int getChosenNumber() { return chosenNumber; }
    public boolean isAlive() { return isAlive; }
    public int getLives() { return lives; }
    public void setChosenNumber(int number) { this.chosenNumber = number; }
}
