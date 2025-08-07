public class Player {

    private final String name;
    private int position = 0;
    private boolean hasStarted = false;

    public Player(String name) {
        this.name = name;
    }

    public void setPosition(int position) {
        this.position = position;
        this.hasStarted = true;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public boolean hasStarted() {
        return hasStarted;
    }

    public void startGame() {
        this.hasStarted = true;
        this.position = 1;
    }
}
