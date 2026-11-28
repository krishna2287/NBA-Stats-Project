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
            System.out.println("2 : Compare Two Players In Same Season");
            System.out.println("3 : Compare Two Players Across Season");
            System.out.println("4 : Display League Leaders");
            System.out.println("5 : Exit");
            System.out.print("Enter Your Choice: ");

            String choice = sc.nextLine();
            //System.out.println("You chose: " + choice);

            switch (choice)
            {
                case "1":
                    System.out.println("You selected choice 1 : Player Search\n");
                    StatsManager selectedManager = selectSeason(sc, manager, manager2);

                    if(selectedManager == null)
                    {
                        break;
                    }
                    System.out.println("Enter Player Name: ");
                    String name = sc.nextLine().trim();
                    Player player = selectedManager.searchPlayer(name);

                    if(player != null)
                    {
                        selectedManager.displayPlayerStats(player);
                    }
                    else
                    {
                        System.out.println("Try again, Player not found");
                    }
                    break;

                case "2":
                    System.out.println("You selected choice 2 : Player Comparison In Same Season\n");

                    StatsManager comparisonManager = selectSeason(sc, manager, manager2);
                    if(comparisonManager == null)
                    {
                        break;
                    }

                    System.out.println("Enter First Player Name: ");
                    String firstPlayer = sc.nextLine().trim();
                    System.out.println("Enter Second Player Name");
                    String secondPlayer = sc.nextLine().trim();

                    Player player1 = comparisonManager.searchPlayer(firstPlayer);
                    Player player2 = comparisonManager.searchPlayer(secondPlayer);

                    if(player1 != null && player2 != null)
                    {
                        comparisonManager.comparePlayers(player1, player2);
                    }
                    else
                    {
                        System.out.println("Either one or both players could not be found");
                    }
                    break;

                case "3":
                    System.out.println("You selected choice 3 : Player Comparison Across Different Seasons\n");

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
                        System.out.println("One or both players could not be found in both seasons");
                    }
                    break;

                case "4":
                    System.out.println("You Selected Choice 4 : League Leaders\n");

                    StatsManager leaderManager = selectSeason(sc, manager, manager2);
                    if(leaderManager == null)
                    {
                        break;
                    }

                    System.out.println("Select Statistic");
                    System.out.println("1: Points Per Game");
                    System.out.println("2: Assists Per Game");
                    System.out.println("3: Rebounds Per Game");
                    System.out.println("4: Steals Per Game");
                    System.out.println("5: Blocks Per Game\n");

                    System.out.print("Enter Your Choice: ");
                    String statChoice = sc.nextLine().trim();
                    //System.out.println("Selected Statistic: " + statChoice);

                    if(statChoice.equals("1") || statChoice.equals("2") || statChoice.equals("3") || statChoice.equals("4") || statChoice.equals("5"))
                    {
                        leaderManager.displayLeagueLeaders(statChoice);
                    }
                    else
                    {
                        System.out.println("Invalid Stat Choice");
                    }
                    break;

                case "5":
                    System.out.println("Thank you for using the NBA Player and Stats Explorer");
                    running = false;
                    break;


                default:
                    System.out.println("Invalid Choice...Please Enter 1, 2, 3, 4, or 5");

            }
            System.out.println();
        }
    }
    public static StatsManager selectSeason(Scanner sc, StatsManager manager, StatsManager manager2)
    {
        System.out.println("Select Season:");
        System.out.println("1: 2024 - 2025");
        System.out.println("2: 2025 - 2026");
        System.out.println("Enter Your Choice, 1 or 2: ");
        String seasonChoice = sc.nextLine().trim();

        if(seasonChoice.equals("1"))
        {
            return manager;
        }
        else if(seasonChoice.equals("2"))
        {
            return manager2;
        }
        else
        {
            System.out.println("Invalid Season Choice");
            return null;
        }
    }
}