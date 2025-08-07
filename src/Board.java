import java.util.List;

public class Board {

    private final int size;
    private final List<Snake> snakes;
    private final List<Ladder> ladders;

    public Board(List<Snake> snakes, List<Ladder> ladders) {
        this.size = 100;
        this.snakes = snakes;
        this.ladders = ladders;
    }

    public int getPosition(int position) {
        // Check for Snakes to Bite
        for(Snake snake : snakes) {
            if(snake.isBite(position)) {
                System.out.println("Bitten by Snake! Go down to " + snake.getEnd());
                return snake.getEnd();
            }
        }
        // Check for Ladders to Climb
        for(Ladder ladder : ladders) {
            if(ladder.isClimb(position)) {
                System.out.println("Climbed Ladder! Go up to " + ladder.getEnd());
                return ladder.getEnd();
            }
        }
        return position;
    }

    public int getSize() {
        return size;
    }
}
