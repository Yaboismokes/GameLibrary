import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class GameLibraryTest
{
    public GameLibraryTest()
    {
    }

    @BeforeEach
    public void setUp()
    {
    }

    @AfterEach
    public void tearDown()
    {
    }

    @Test
    public void testRateGame(int ID, double rating)
    {
        GameLibrary testGameLibrary = new GameLibrary();
        if (testGameLibrary.findGameByID(ID) == null) {
            assertEquals(false, testGameLibrary.rateGame(ID, rating));
        }
        if (rating < 1 || rating > 10) {
            assertEquals(false, testGameLibrary.rateGame(ID, rating));
        }
        assertEquals(true, testGameLibrary.rateGame(ID, rating));
    }
    
    @Test
    public void testListAllGames()
    {
        GameLibrary testGameLibrary = new GameLibrary();
        assertEquals(true, testGameLibrary.listAllGames());
    }
    
    @Test
    public void testPrintGameDetails(int ID)
    {
        GameLibrary testGameLibrary = new GameLibrary();
        if (testGameLibrary.findGameByID(ID) == null) {
            assertEquals(false, testGameLibrary.printGameDetails(ID));
        }
        assertEquals(true, testGameLibrary.printGameDetails(ID));
    }
    
    @Test
    public void testListSessions()
    {
        GameLibrary testGameLibrary = new GameLibrary();
        if (testGameLibrary.sessions.isEmpty()) {
            assertEquals(false, testGameLibrary.listSessions());
        } else {
            assertEquals(true, testGameLibrary.listSessions());
        }
    }
    
    @Test
    public void testPrintTotalMinutesPlayed(int ID)
    {
        GameLibrary testGameLibrary = new GameLibrary();
        if (testGameLibrary.findGameByID(ID) == null) {
            assertEquals(false, testGameLibrary.listSessions());
        } else {
            assertEquals(true, testGameLibrary.listSessions());
        }
    }
}