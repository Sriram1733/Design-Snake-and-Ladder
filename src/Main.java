import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Design Snake and Ladder");

        // Add Snakes to the Board
        List<Snake> snakes = Arrays.asList(new Snake(27,7),
                new Snake(36,9),
                new Snake(88,22),
                new Snake(97,3));

        // Add Ladders to the Board
        List<Ladder> ladders = Arrays.asList(new Ladder(5,56),
                new Ladder(8,45),
                new Ladder(72,96));

        Board board = new Board(snakes, ladders);

        System.out.print("Enter a number of players want to play: ");

        // Add players to the list
        List<Player> players = new ArrayList<>();
        int player = sc.nextInt();

        for(int i=0;i<player;i++) {
            System.out.print("Enter a name of the player: ");
            String name = sc.next();
            players.add(new Player(name));
        }
        System.out.println();

        Game game = new Game(players,board);
        game.start();
    }
}