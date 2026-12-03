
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
      public static void main(String[] args)
    {
        Menu menu = new Menu();
        menu.run();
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
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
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
                    System.out.println("Invalid option, please choose 0-9.");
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

    private void listGamesBy()
    {
        System.out.println("1. Genre");
        System.out.println("2. Platform");
        System.out.println("3. Age rating");
        int choice = readInt("List games by: ");
        if (choice == 1) {
            library.listAllGamesByGenre(readGenre());
        } else if (choice == 2) {
            library.listAllGamesByPlatform(readPlatform());
        } else if (choice == 3) {
            library.listAllGamesByAgeRating(readAgeRating());
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private void addGame()
    {
        System.out.println("1. Single-player game");
        System.out.println("2. Multiplayer game");
        int type = readInt("Type of game: ");
        if (type == 1) {
            addSinglePlayerGame();
        } else if (type == 2) {
            addMultiPlayerGame();
        } else {
            System.out.println("Invalid choice.");
        }
    }

    private void rateGame()
    {
        int id = readInt("Game ID: ");
        double rating = readDouble("Rating (1-10): ");
        library.rateGame(id, rating);
    }

    private void addSinglePlayerGame()
    {
        String title = readString("Title: ");
        String author = readString("Author: ");
        Platform platform = readPlatform();
        Genre genre = readGenre();
        AgeRating ageRating = readAgeRating();
        int hours = readInt("Hours to finish: ");
        library.addSinglePlayerGame(author, platform, genre, ageRating, title, hours);
        System.out.println("Game added.");
    }

    private void addMultiPlayerGame()
    {
        String title = readString("Title: ");
        String author = readString("Author: ");
        Platform platform = readPlatform();
        Genre genre = readGenre();
        AgeRating ageRating = readAgeRating();
        int maxPlayers = readInt("Max players: ");
        library.addMultiPlayerGame(author, platform, genre, ageRating, title, maxPlayers);
        System.out.println("Game added.");
    }

    private void startGameSession()
    {
        int id = readInt("Game ID: ");
        int start = readInt("Start minute (for example 870 for 2:30 PM): ");
        int end = readInt("End minute: ");
        library.logSession(id, start, end);
    }

    private String readString(String prompt)
    {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private int readInt(String prompt)
    {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Please enter a whole number: ");
        }
        int number = scanner.nextInt();
        scanner.nextLine();
        return number;
    }

    private double readDouble(String prompt)
    {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Please enter a number: ");
        }
        double number = scanner.nextDouble();
        scanner.nextLine();
        return number;
    }

    private Genre readGenre()
    {
        Genre[] genres = Genre.values();
        for (int i = 0; i < genres.length; i++) {
            System.out.println((i + 1) + ". " + genres[i]);
        }
        int choice = readInt("Choose a genre: ");
        while (choice < 1 || choice > genres.length) {
            choice = readInt("Invalid choice, try again: ");
        }
        return genres[choice - 1];
    }

    private Platform readPlatform()
    {
        Platform[] platforms = Platform.values();
        for (int i = 0; i < platforms.length; i++) {
            System.out.println((i + 1) + ". " + platforms[i]);
        }
        int choice = readInt("Choose a platform: ");
        while (choice < 1 || choice > platforms.length) {
            choice = readInt("Invalid choice, try again: ");
        }
        return platforms[choice - 1];
    }

    private AgeRating readAgeRating()
    {
        AgeRating[] ratings = AgeRating.values();
        for (int i = 0; i < ratings.length; i++) {
            System.out.println((i + 1) + ". " + ratings[i]);
        }
        int choice = readInt("Choose an age rating: ");
        while (choice < 1 || choice > ratings.length) {
            choice = readInt("Invalid choice, try again: ");
        }
        return ratings[choice - 1];
    }

}