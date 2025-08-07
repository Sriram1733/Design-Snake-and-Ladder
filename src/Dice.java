public class Dice {

    private final int faces;

    public Dice(int faces) {
        this.faces = faces;
    }

    public int roll() {
        return 1 + (int) (Math.random() * faces);
    }
}
