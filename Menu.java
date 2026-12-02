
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
        System.out.println();
        System.out.println("========== GAME LIBRARY ==========");
        System.out.println("1. Print library details");
        System.out.println("2. List all games");
        System.out.println("3. List games by genre, platform, age rating");
        System.out.println("4. List top-rated games");
        System.out.println("5. Print game details");
        System.out.println("6. Rate a game");
        System.out.println("7. Start a game session");
        System.out.println("8. Print gamr session log");
        System.out.println("9. Add your own game");
        System.out.println("0. EXIT");
        System.out.println("====================================");
        
    }
    private void listGameBy() {
        System.out.println("1. Genre");
        System.out.println("2. Platform");
        System.out.println("3. Age rating");
        System.out.println("List games by: ");
        if( choice == 1) {
        library.listAllGamesByGenre(readGenre());
    }
    




}
}