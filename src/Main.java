import java.util.*;

public class Main
{
    public static void main(String[] args)
    {
        StatsManager manager = new StatsManager();
        manager.loadPlayers("data/2024-25-player-season-totals.csv");

        StatsManager manager2 = new StatsManager();
        manager2.loadPlayers("data/2025-26-player-season-totals.csv");

        Scanner sc = new Scanner (System.in);

        boolean running = true;
        while (running)
        {
            System.out.println("---------------------");
            System.out.println("Welcome to the NBA Player and Stats Explorer");
            //System.out.println("Enter one of the following number choices");
            System.out.println("1 : Search For Player");
            System.out.println("2 : Compare Two players");
            System.out.println("3 : Compare Two Players Across Season");
            System.out.println("4 : Exit");
            System.out.print("Enter Your Choice: ");

            String choice = sc.nextLine();
            //System.out.println("You chose: " + choice);

            switch (choice)
            {
                case "1":
                    System.out.println("You selected choice 1 : Player Search");
                    System.out.println("Enter Player Name: ");
                    String name = sc.nextLine().trim();
                    Player player = manager.searchPlayer(name);

                    if(player != null)
                    {
                        manager.displayPlayerStats(player);
                    }
                    else
                    {
                        System.out.println("Try again, Player not found");
                    }
                    break;

                case "2":
                    System.out.println("You selected choice 2 : Player Comparison");
                    System.out.println("Enter First Player Name: ");
                    String firstPlayer = sc.nextLine().trim();
                    System.out.println("Enter Second Player Name");
                    String secondPlayer = sc.nextLine().trim();

                    Player player1 = manager.searchPlayer(firstPlayer);
                    Player player2 = manager.searchPlayer(secondPlayer);

                    if(player1 != null && player2 != null)
                    {
                        manager.comparePlayers(player1, player2);
                    }
                    else
                    {
                        System.out.println("Either one or both players could not be found");
                    }
                    break;

                case "3":
                    System.out.println("You selected choice 3 : Player Comparison Across Season");

                    System.out.println("Enter Player Name for 2024 - 2025: ");
                    String firstSeasonPlayer = sc.nextLine().trim();

                    System.out.println("Enter Player Name for 2025 - 2026: ");
                    String secondSeasonPlayer = sc.nextLine().trim();

                    Player season1 = manager.searchPlayer(firstSeasonPlayer);
                    Player season2 = manager2.searchPlayer(secondSeasonPlayer);

                    if(season1 != null && season2 != null)
                    {
                        manager.comparePlayers(season1, season2);
                    }
                    else
                    {
                        System.out.println("Player could not be found in both seasons");
                    }
                    break;

                case "4":
                    System.out.println("Thank you for using the NBA Player and Stats Explorer");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid Choice...Please Enter 1, 2, 3, or 4");

            }
            System.out.println();
        }
    }
}