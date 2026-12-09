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
    public void testRateGame()
    {
        GameLibrary testGameLibrary = new GameLibrary();
        assertEquals(true, testGameLibrary.rateGame(1, 5.5));
    }
    
    @Test
    public void testListAllGames()
    {
        GameLibrary testGameLibrary = new GameLibrary();
        assertEquals(true, testGameLibrary.listAllGames());
    }

    @Test
    public void testPrintGameDetails()
    {
        GameLibrary testGameLibrary = new GameLibrary();
        assertEquals(true, testGameLibrary.printGameDetails(1));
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
    
}