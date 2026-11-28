public class Main
{
    public static void main(String[] args)
    {
        StatsManager manager = new StatsManager();

        manager.loadPlayers("data/2024-25-player-season-totals.csv");
    }
}