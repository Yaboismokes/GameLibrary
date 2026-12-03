import java.util.ArrayList;

/**
 * Write a description of class GameLibrary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameLibrary
{
    private ArrayList<Game> games = new ArrayList<>();
    public ArrayList<Session> sessions = new ArrayList<>();
    private final String LIBRARY_AUTHORS = "Library made by: Asher L. and Herbert C.";
    private final String LIBRARY_CREATION_DATE = "Library created on November 25th, 2026.";
    private final String LIBRARY_COMPLETION_DATE = "Library released for use on December xth, 2026.";

    public GameLibrary()
    {
        addSinglePlayerGame("author1", Platform.XBOX, Genre.RPG, AgeRating.E, "Game 1", 12);
        setGameRating(1, 5.6);
        addMultiPlayerGame("author2", Platform.PC, Genre.ACTION, AgeRating.E10, "Game 2", 4);
        setGameRating(2, 9.8);
    }

    public void addSinglePlayerGame(String author, Platform platform, Genre genre, AgeRating ageRating, String gameTitle, int hoursToFinish)
    {
        Game newGame = new SinglePlayer(author, platform, genre, ageRating, gameTitle, hoursToFinish);
        newGame.setID(games.size() + 1);
        games.add(newGame);
    }

    public void addMultiPlayerGame(String author, Platform platform, Genre genre, AgeRating ageRating, String gameTitle, int maxPlayers)
    {
        Game newGame = new MultiPlayer(author, platform, genre, ageRating, gameTitle, maxPlayers);
        newGame.setID(games.size() + 1);
        games.add(newGame);
    }

    public void printLibraryDetails()
    {
        System.out.println(LIBRARY_AUTHORS);
        System.out.println(LIBRARY_CREATION_DATE);
        System.out.println(LIBRARY_COMPLETION_DATE);
    }

    public boolean printGameDetails(int ID)
    {
        Game game = findGameByID(ID);
        if (game == null) {
            System.out.println("No game was found with ID " + ID);
            return false;
        } else { 
            System.out.println(game.getGameDetails());
            return true;
        }
    }

    public Game findGameByID(int ID)
    {
        for (Game game : games) {
            if (game.getID() == ID) {
                return game;
            }
        }
        return null;
    }

    public boolean listAllGames()
    {
        if (games.isEmpty()) {
            System.out.println("No games in the library.");
            return false;
        } else {
            System.out.println("----- All Games -----");
            for (Game game: games) {
                System.out.println(game.getID() + ". " + game.getTitle());
            }
            return true;
        }
    }

    public boolean listAllGamesByGenre(Genre genre)
    {
        boolean found = false;
        if (games.isEmpty()) {
            System.out.println("No games in the library.");
            return false;
        } else {
            System.out.println("----- All " + genre + " Games -----");
            for (Game game: games) {
                if (game.getGenre() == genre) {
                    System.out.println("- " + game.getTitle());
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No games in the library of this genre.");
                return false;
            }
            return true;
        }
    }

    public void listAllGamesByPlatform(Platform platform)
    {
        boolean found = false;
        if (games.isEmpty()) {
            System.out.println("No games in the library.");
            return;
        } else {
            System.out.println("----- All " + platform + " Games -----");
            for (Game game: games) {
                if (game.getPlatform() == platform) {
                    System.out.println("- " + game.getTitle());
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No games in the library of this platform.");
            }
        }
    }

    public void listAllGamesByAgeRating(AgeRating ageRating)
    {
        boolean found = false;
        if (games.isEmpty()) {
            System.out.println("No games in the library.");
            return;
        } else {
            System.out.println("----- All " + ageRating + " Games -----");
            for (Game game: games) {
                if (game.getAgeRating() == ageRating) {
                    System.out.println("- " + game.getTitle());
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No games in the library of this age rating.");
            }
        }
    }

    public boolean rateGame(int ID, double rating)
    {
        if (rating < 1 || rating > 10) {
            System.out.println("Rating must be between 1 and 10 inclusive.");
            return false;
        }
        Game ratedGame = findGameByID(ID);
        if (ratedGame == null) {
            System.out.println("No game found with ID " + ID);
            return false;
        } else {
            ratedGame.calculateRating(rating);
            System.out.println("Rating successful. New average rating for " + ratedGame.getTitle() + " is: " + ratedGame.getRating());
            return true;
        }
    }

    public void listAllGamesByRating()
    {
        ArrayList<Game> sortedGamesByRating = new ArrayList<>(games);
        for (int i = 0; i < sortedGamesByRating.size() - 1; i++) {
            int highest = i;
            for (int j = i + 1; j < sortedGamesByRating.size(); j++) {
                if (sortedGamesByRating.get(j).getRating() > sortedGamesByRating.get(highest).getRating()) {
                    highest = j;
                }
            }
            Game temp = sortedGamesByRating.get(i);
            sortedGamesByRating.set(i, sortedGamesByRating.get(highest));
            sortedGamesByRating.set(highest, temp);
        }
    }

    public void setGameRating(int ID, double rating)
    {
        if (rating < 1 || rating > 10) {
            System.out.println("Rating must be between 1 and 10 inclusive.");
            return;
        }
        Game ratedGame = findGameByID(ID);
        if (ratedGame == null) {
            System.out.println("No game found with ID " + ID);
        } else {
            ratedGame.setRating(rating);
        }
    }

    public void listTopRated()
    {
        if (games.isEmpty()) {
            System.out.println("No games in the library.");
            return;
        }
        ArrayList<Game> sortedGamesByRating = new ArrayList<>(games);
        // Selection sort: puts the highest rated game first
        for (int i = 0; i < sortedGamesByRating.size() - 1; i++) {
            int highest = i;
            for (int j = i + 1; j < sortedGamesByRating.size(); j++) {
                if (sortedGamesByRating.get(j).getRating() > sortedGamesByRating.get(highest).getRating()) {
                    highest = j;
                }
            }
            Game temp = sortedGamesByRating.get(i);
            sortedGamesByRating.set(i, sortedGamesByRating.get(highest));
            sortedGamesByRating.set(highest, temp);
        }

        System.out.println("----- Top Rated Games -----");
        for (Game game : sortedGamesByRating) {
            System.out.println(game.getRating() + ": " + game.getTitle());
        }
    }

    public void logSession(int ID, int startTimeMinute, int endTimeMinute)
    {
        if (startTimeMinute < 0 || endTimeMinute <= startTimeMinute) {
            System.out.println("The start must be 0 or more, and the end must be after the start.");
            return;
        }
        Game game = findGameByID(ID);
        if (game == null) {
            System.out.println("No game found with ID " + ID);
        } else {
            Session newSession = game.startSession(startTimeMinute, endTimeMinute);
            sessions.add(newSession);
            System.out.println("Session logged for " + game.getTitle() + ": " + newSession.getMinutesPlayed() + " minutes.");
        }
    }

    public boolean listSessions()
    {
        if (sessions.isEmpty()) {
            System.out.println("No sessions have been logged yet.");
            return false;
        } else {
            System.out.println("----- All Sessions -----");
            for (Session session : sessions) {
                System.out.println(session.getSessionDetails());
            }
            return true;
        }
    }

    public boolean printTotalMinutesPlayed(int ID)
    {
        Game game = findGameByID(ID);
        if (game == null) {
            System.out.println("No game found with ID " + ID);
            return false;
        } else { 
            int total = 0;
            for (Session session : sessions) {
                if (session.getGameID() == ID) {
                    total += session.getMinutesPlayed();
                }
            }
            System.out.println("Total time played for " + game.getTitle() + ": " + total + " minutes.");
            return true;
        }
    }
}