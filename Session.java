
/**
 * Write a description of class Session here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Session
{
    private int minutesPlayed;
    private int startTimeMinute;
    private int endTimeMinute;
    private int gameID;

    public Session(int gameID, int startTimeMinute, int endTimeMinute)
    {
        this.gameID = gameID;
        this.startTimeMinute = startTimeMinute;
        this.endTimeMinute = endTimeMinute;
        this.minutesPlayed = endTimeMinute - startTimeMinute;

    }

    public int getGameID()
    {
        return gameID;
    }

    public int getMinutesPlayed() {
        return minutesPlayed;
    }

    public String getSessionDetails() {
        return "Game ID: " + gameID
        + " | Start minute: " + startTimeMinute
        + " | End minute: " + endTimeMinute
        + " | Minutes Played: " + minutesPlayed;
    }

    public String toString()
    {
        return "Game " + gameID + ": " + minutesPlayed + " minutes (minute "
        + startTimeMinute + " to " + endTimeMinute + ")";
    }

    public boolean equals(Object other)
    {
        if (!(other instanceof Session)) {
            return false;
        }
        Session otherSession = (Session) other;
        return gameID == otherSession.gameID
        && startTimeMinute == otherSession.startTimeMinute
        && endTimeMinute == otherSession.endTimeMinute;
    }

    public void testMinutesPlayed()
    {
        Session testSession = new Session(1, 870, 915);
        if (testSession.getMinutesPlayed() == 45) {
            System.out.println("testMinutesPlayed PASSED");
        } else {
            System.out.println("testMinutesPlayed FAILED: expected 45 but got " + testSession.getMinutesPlayed());
        }
    }

    public void testEquals()
    {
        Session first = new Session(1, 870, 915);
        Session same = new Session(1, 870, 915);
        Session different = new Session(2, 870, 915);
        if (first.equals(same) && !first.equals(different)) {
            System.out.println("testEquals PASSED");
        } else {
            System.out.println("testEquals FAILED");
        }
    }

}