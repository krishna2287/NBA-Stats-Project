import java.util.*;

/*
This class is used as the main class for the project. It loads both NBA season datasets,
displays the interactive menu, and handles user input for player searches, player comparison,
and league leader rankings.
This class also contains a helper method that allows users to select a specific season
 */
public class Main
{
    public static void main(String[] args)
    {
        //Create separate StatsManager for each NBA season.
        //keeping the datasets separate allows for user to search within specific season
        //and also compare across seasons.
        StatsManager manager = new StatsManager();
        manager.loadPlayers("data/2024-25-player-season-totals.csv");

        StatsManager manager2 = new StatsManager();
        manager2.loadPlayers("data/2025-26-player-season-totals.csv");

        //Creates scanner that is used to receive the user input throughout
        Scanner sc = new Scanner (System.in);

        //this keeps the program running until the user selects the exit option
        //also allows to perform multiple operations without having to rerun and restart every time
        boolean running = true;
        while (running)
        {
            //These print statements display the menu to the user and prompts the user for a choice
            System.out.println("---------------------");
            System.out.println("Welcome to the NBA Player and Stats Explorer");
            System.out.println("1 : Search For Player");
            System.out.println("2 : Compare Two Players In Same Season");
            System.out.println("3 : Compare Two Players Across Season");
            System.out.println("4 : Display League Leaders");
            System.out.println("5 : Exit");
            System.out.print("Enter Your Choice: ");

            //Used .trim to remove and handle leading and trailing spaces from user input
            String choice = sc.nextLine().trim();

            //runs features based on the user's menu selections
            switch (choice)
            {
                //If the user enters 1, search for one player in a selected season and display stats
                case "1":
                    System.out.println("You selected choice 1 : Player Search\n");

                    //This is to determine which season's dataset should be used
                    StatsManager selectedManager = selectSeason(sc, manager, manager2);

                    //return to menu if user selected invalid season
                    if(selectedManager == null)
                    {
                        break;
                    }

                    //Receives the player's name and the selected season
                    System.out.println("Enter Player Name: ");
                    String name = sc.nextLine().trim();
                    Player player = selectedManager.searchPlayer(name);

                    //Only displays the statistics if the player was found, prints error statement if not found
                    if(player != null)
                    {
                        selectedManager.displayPlayerStats(player);
                    }
                    else
                    {
                        System.out.println("Try again, Player not found");
                    }
                    break;

                //Option 2 is to compare two players in the same season
                case "2":
                    System.out.println("You selected choice 2 : Player Comparison In Same Season\n");

                    //Select the season that will be used for both players
                    StatsManager comparisonManager = selectSeason(sc, manager, manager2);
                    //Like before, make sure it is a valid season
                    if(comparisonManager == null)
                    {
                        break;
                    }

                    //Collects the names of the two players that user wants to compare
                    System.out.println("Enter First Player Name: ");
                    String firstPlayer = sc.nextLine().trim();
                    System.out.println("Enter Second Player Name");
                    String secondPlayer = sc.nextLine().trim();

                    //search for both players within the same season selected by user
                    Player player1 = comparisonManager.searchPlayer(firstPlayer);
                    Player player2 = comparisonManager.searchPlayer(secondPlayer);

                    //Makes sure that both players exist before the statistics can be compared
                    //gives an error message otherwise
                    if(player1 != null && player2 != null)
                    {
                        comparisonManager.comparePlayers(player1, player2);
                    }
                    else
                    {
                        System.out.println("Either one or both players could not be found");
                    }
                    break;

                //Option three compares players from two different NBA seasons
                case "3":
                    System.out.println("You selected choice 3 : Player Comparison Across Different Seasons\n");

                    //Collects a name from the 2024 - 2025 season
                    System.out.println("Enter Player Name for 2024 - 2025: ");
                    String firstSeasonPlayer = sc.nextLine().trim();

                    //Collects a name from the 2025 - 2026 season
                    System.out.println("Enter Player Name for 2025 - 2026: ");
                    String secondSeasonPlayer = sc.nextLine().trim();

                    //Search each of them separately to retrieve statistics from correct season for each player
                    Player season1 = manager.searchPlayer(firstSeasonPlayer);
                    Player season2 = manager2.searchPlayer(secondSeasonPlayer);

                    //make sure that the players from each season are not null, and print error message if they are
                    if(season1 != null && season2 != null)
                    {
                        manager.comparePlayers(season1, season2);
                    }
                    else
                    {
                        System.out.println("One or both players could not be found in both seasons");
                    }
                    break;

                //Option 4 displays the league leaders in a user selected statistical category
                case "4":
                    System.out.println("You Selected Choice 4 : League Leaders\n");

                    //selects the season that will be used to compare stats / rankings
                    StatsManager leaderManager = selectSeason(sc, manager, manager2);
                    if(leaderManager == null)
                    {
                        break;
                    }

                    //Displays the five available categories that the user can select from
                    System.out.println("Select Statistic");
                    System.out.println("1: Points Per Game");
                    System.out.println("2: Assists Per Game");
                    System.out.println("3: Rebounds Per Game");
                    System.out.println("4: Steals Per Game");
                    System.out.println("5: Blocks Per Game\n");

                    System.out.print("Enter Your Choice: ");
                    String statChoice = sc.nextLine().trim();

                    //Makes sure that the choice from the user is between 1-5, prints error message if otherwise
                    if(statChoice.equals("1") || statChoice.equals("2") || statChoice.equals("3") || statChoice.equals("4") || statChoice.equals("5"))
                    {
                        //pass in the selected category so it can sort and display the top 10 to the user
                        leaderManager.displayLeagueLeaders(statChoice);
                    }
                    else
                    {
                        System.out.println("Invalid Stat Choice");
                    }
                    break;

                //Option 5 exits the application and ends the program
                case "5":
                    System.out.println("Thank you for using the NBA Player and Stats Explorer");

                    //sets running equal to false which ends the ongoing while loop
                    running = false;
                    break;

                //If the user enters anything other than 1-5 or if the user enters empty input
                //the loop reruns so the user can try again.
                default:
                    System.out.println("Invalid Choice...Please Enter 1, 2, 3, 4, or 5");

            }
            //this is just for spacing to make the outputs more readable
            System.out.println();
        }
        //closes the Scanner after exiting
        sc.close();
    }

    //Helper method that allows the user to select a specific NBA season
    //method is used for player searches, same season comparisons, and also league leader rankings
    //makes it easier to avoid having to repeat season selection code
    public static StatsManager selectSeason(Scanner sc, StatsManager manager, StatsManager manager2)
    {
        //displays the available seasons to the user and also reads in the user input
        System.out.println("Select Season:");
        System.out.println("1: 2024 - 2025");
        System.out.println("2: 2025 - 2026");
        System.out.println("Enter Your Choice, 1 or 2: ");
        String seasonChoice = sc.nextLine().trim();

        //Returns the corresponding StatsManager with the season, and prints an error message if
        //user selects something other than 1 or 2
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
            //returns null so current operation stops and returns user to main menu
            System.out.println("Invalid Season Choice");
            return null;
        }
    }
}