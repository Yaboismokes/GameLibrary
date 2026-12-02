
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

}