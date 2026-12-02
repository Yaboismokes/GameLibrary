
import java.util.Scanner;
/**

 * Write a description of class Menu here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Menu
{

    /**
     * Constructor for objects of class Menu
     */
    private GameLibrary library = new GameLibrary();
    private Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Menu menu = new Menu();
        Menu.run();

    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public void run()
    {
        boolean running = true;
        while(running) {
            printMenu();
            int choice = new readInt("Choose an option");
            System.out.println();
            switch (choice) {
                case 1:
                    library.printLibraryDetails();
                    break;
                case 2:
                    library.listAllGames();
                    break;
                case 3:
                    listGamesBy();
                    break;
                case 4:
                    library.listTopRated();
                    break;
                case 5:
                    library.printGameDetails(readInt("Game ID: "));
                    break;
                case 6:
                    rateGame();
                    break;
                case 7:
                    startGameSession();
                    break;
                case 8:
                    library.listSessions();
                    break;
                case 9:
                    addGame();
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default: 
                    System.out.println("Invalid option, please choose 0-9");
            }
        }
    }
    private void printMenu() {
        
    }






}