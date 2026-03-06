import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

/*represent player*/

public class Player {

    private int coins;
    private int position;

    private final String SAVE_FILE = "save.txt";

    /*create player*/

    public Player() {

        coins = 0;
        position = 5;

    }

    /*move player left*/

    public void moveLeft() {

        position--;

        if (position < 0) {
            position = 0;
        }

    }

    /*move player right*/
    public void moveRight() {

        position++;

        if (position > 9) {
            position = 9;
        }

    }

    /*add coin*/

    public void addCoin() {

        coins++;

    }

    /*return coin count*/

    public int getCoins() {

        return coins;

    }

    /*return player position*/

    public int getPosition() {

        return position;

    }

    /*save coins to file*/

    public void saveCoins() {

        try {

            FileWriter writer = new FileWriter(SAVE_FILE);
            writer.write(Integer.toString(coins));
            writer.close();

        } catch (Exception e) {

            System.out.println("Save error.");

        }

    }

    /*load coins from file*/
    
    public void loadCoins() {

        try {

            File file = new File(SAVE_FILE);

            if (file.exists()) {

                Scanner reader = new Scanner(file);
                coins = reader.nextInt();
                reader.close();

            }

        } catch (Exception e) {

            System.out.println("Load error.");

        }

    }

}