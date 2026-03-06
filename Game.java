import java.util.Random;
import java.util.Scanner;

/*control game*/
public class Game {

    private Player player;
    private Scanner scanner;
    private Random random;
    private boolean running;

    private int coinPosition;

    /*game instance*/

    public Game() {

        player = new Player();
        scanner = new Scanner(System.in);
        random = new Random();

        running = true;

        player.loadCoins();
        spawnCoin();

    }

    /*game loop*/
    public void start() {

        System.out.println("Welcome to Coin Hunter Game !");
        System.out.println("Collect coins by moving and attacking. Save your progress when you quit.");
        System.out.println(" Easy cheesy fun :>>>");

        while (running) {

            drawMap();
            System.out.println("Coins collected: " + player.getCoins());

            System.out.println("\n1 Move Left");
            System.out.println("2 Move Right");
            System.out.println("3 Attack");
            System.out.println("4 Collect Coin");
            System.out.println("5 Save and Quit");

            int choice = scanner.nextInt();

            if (choice == 1) {
                player.moveLeft();
            } else if (choice == 2) {
                player.moveRight();
            } else if (choice == 3) {
                attack();
            } else if (choice == 4) {
                collectCoin();
            } else if (choice == 5) {
                quit();
            }

        }

    }

    /*game map*/
     
    private void drawMap() {

        for (int i = 0; i < 10; i++) {

            if (i == player.getPosition()) {
                System.out.print("P ");
            } else if (i == coinPosition) {
                System.out.print("C ");
            } else {
                System.out.print(". ");
            }

        }

        System.out.println();

    }

    /*sqawn random coin*/

    private void spawnCoin() {

        coinPosition = random.nextInt(10);

    }

    /*actack & check box*/

    private void attack() {

        System.out.println("You swing your sword!");

        int playerPos = player.getPosition();

        if (Math.abs(playerPos - coinPosition) <= 1) {

            player.addCoin();
            System.out.println("Your attack hit the coin!");
            spawnCoin();

        } else {

            System.out.println("Your attack hit nothing.");

        }

    }

    /*collect coin*/

    private void collectCoin() {

        if (player.getPosition() == coinPosition) {

            player.addCoin();
            System.out.println("You collected a coin!");
            spawnCoin();

        } else {

            System.out.println("No coin here.");

        }

    }

    /*save and quit*/

    private void quit() {

        player.saveCoins();
        System.out.println("Hard to say goodbye, but see you next time!");
        running = false;

    }

}