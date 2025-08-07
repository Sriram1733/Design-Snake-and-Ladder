import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Game {

    private final Queue<Player> players;
    private final Board board;
    private final Dice dice;
    private boolean gameOver;

    public Game(List<Player> players, Board board) {
        this.players = new LinkedList<>(players);
        this.board = board;
        this.dice = new Dice(6);
    }

    public void start() {
        System.out.println("Game has started..");
        System.out.println("--------------------------------------");
        while(!gameOver) {
            Player currentPlayer = players.poll();
            System.out.println(currentPlayer.getName() + "'s turn");
            int roll = dice.roll();
            System.out.println("Rolled: " + roll);

            if (!currentPlayer.hasStarted()) {
                if (roll == 1) {
                    currentPlayer.startGame();
                    System.out.println(currentPlayer.getName() + " rolled 1 and enters the game at position 1.");
                } else {
                    System.out.println(currentPlayer.getName() + " hasn't started yet. Needs to roll 1.");
                }
            } else {
                int nextPosition = currentPlayer.getPosition() + roll;

                if (nextPosition > board.getSize()) {
                    System.out.println("Roll exceeds board limit. Stay at " + currentPlayer.getPosition());
                } else {
                    nextPosition = board.getPosition(nextPosition);
                    currentPlayer.setPosition(nextPosition);
                    System.out.println(currentPlayer.getName() + " move to " + nextPosition);
                    if (nextPosition == board.getSize()) {
                        System.out.println("The game is over " + currentPlayer.getName() + " Wins..");
                        gameOver = true;
                        break;
                    }
                }
            }
            players.offer(currentPlayer);
            System.out.println("--------------------------------------");
        }
    }
}
