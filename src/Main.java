public class Main
{
    public static void main(String[] args)
    {
        Player player = new Player(
                "2024-25", "Test Player", "LAL", "G",
                25, 50, 100, 50, 150,
                0.5, 0.4, 0.8,
                25.0, 5.0, 7.0
        );

        System.out.println(player.getName());
        System.out.println(player.getTeam());
        System.out.println(player.getPointsPerGame());
        System.out.println(player.getStealsPerGame());
        System.out.println(player.getBlocksPerGame());
        System.out.println(player.getTurnoversPerGame());
    }
}