import java.io.*;

/*
This class loads in the NBA player statistics from the CSV files and stores them in an array.
It allows users to search for players, compare statistics, and display league leaders in
various statistical categories.
 */

public class StatsManager
{
    //Stores player objects and keeps track of how many players have been loaded
    private Player[] players;
    private int playerCount;

    //Initializes empty array with enough capacity to store all players
    public StatsManager()
    {
        players = new Player[1500];
        playerCount = 0;
    }

    //This method loads player information from the file into the players array.
    public void loadPlayers(String filename)
    {
        //BufferedReader reads in the file line by line
        try(BufferedReader br = new BufferedReader(new FileReader(filename)))
        {
            //Skip the header row because it contains the column names instead of the actual data
            br.readLine();
            String line;

            //Continue reading until the end of the CSV file is reached
            while((line = br.readLine()) != null)
            {
               //Splits each row into each of the 15 individual values while preserving the empty columns.
               String[] parts = line.split(",", -1);

               //Skips rows that do not contain all the required 15 columns
               if(parts.length != 15)
               {
                   System.out.println("Does not contain 15 valid data columns");
                   continue;
               }

               //This is to prevent adding players beyond the array capacity
               if(playerCount >= players.length)
               {
                   System.out.println("Array is full");
                   break;
               }

               //Create a player object by converting the CSV values into their required data types
               //Converted some values into integers and doubles so they can be used for calculations later
               Player player = new Player(
                       parts[0], parts[1], parts[2], parts[3],
                       Integer.parseInt(parts[4]),
                       Integer.parseInt(parts[5]),
                       Integer.parseInt(parts[6]),
                       Integer.parseInt(parts[7]),
                       Integer.parseInt(parts[8]),
                       Double.parseDouble(parts[9]),
                       Double.parseDouble(parts[10]),
                       Double.parseDouble(parts[11]),
                       Double.parseDouble(parts[12]),
                       Double.parseDouble(parts[13]),
                       Double.parseDouble(parts[14])
               );

               //Store the player in the next available array position and increase/update player count.
               players[playerCount] = player;
               playerCount++;
            }

            System.out.println("Players loaded: " + playerCount);
        }

        //Handle potential errors with the file without crashing
        catch (IOException e)
        {
            System.out.println("File reading error: " + filename);
        }

        //Handles invalid numerical values that cannot be converted into integers or doubles
        catch(NumberFormatException e)
        {
            System.out.println("Invalid numerical data");
        }
    }

    //Searches for a player by name and returns the matching Player object
    public Player searchPlayer(String name)
    {
        //Searches through occupied array positions instead of the whole array
        for(int i = 0; i < playerCount; i++)
        {
            //Ignores capitalization so users do not have to enter the name exactly as it appears in dataset
            if(players[i].getName().equalsIgnoreCase(name))
            {
                return players[i];
            }
        }
        //return null if no matching player is found
        return null;
    }

    //This method is used to display an individual player's information and statistics in correct format
    public void displayPlayerStats(Player player)
    {
        //Displays the simple and generic player information that does not need formatted
        System.out.println("Player: " + player.getName());
        System.out.println("Season: " + player.getSeason());
        System.out.println("Team: " + player.getTeam());
        System.out.println("Position: " + player.getPosition());
        System.out.println("Age: " + player.getAge());
        System.out.println("Games Played: " + player.getGamesPlayed());

        //Displays per game statistics that are rounded to the nearest decimal place
        System.out.println(String.format("Points Per Game: %.1f", player.getPointsPerGame()));
        System.out.println(String.format("Assists Per Game: %.1f", player.getAssistsPerGame()));
        System.out.println(String.format("Rebounds Per Game: %.1f", player.getReboundsPerGame()));
        System.out.println(String.format("Steals Per Game: %.1f", player.getStealsPerGame()));
        System.out.println(String.format("Blocks Per Game: %.1f", player.getBlocksPerGame()));
        System.out.println(String.format("Turnovers Per Game: %.1f", player.getTurnoversPerGame()));

        //Displays the percentages
        //Multiplied by 100 because they are stored as decimals in the dataset, and percentages are easier to read
        System.out.println(String.format("Field Goal Percentage: %.1f%%", player.getFieldGoalPercentage() * 100));
        System.out.println(String.format("Three Point Percentage: %.1f%%", player.getThreePointPercentage() * 100));
        System.out.println(String.format("Free Throw Percentage: %.1f%%", player.getFreeThrowPercentage() * 100));
    }

    //This method is used to show two players statistics side by side
    //Works with both same season and cross season comparisons
    public void comparePlayers(Player player1, Player player2)
    {
        //Use a fixed width and left align to make it easier to understand and compare stats
        System.out.println(String.format("%-25s %-25s %-25s", "Statistic", player1.getName(), player2.getName()));
        System.out.println("-----------------------------------------------------------------");

        //Displays the general information about both players
        System.out.println(String.format("%-25s %-25s %-25s", "Team", player1.getTeam(), player2.getTeam()));
        System.out.println(String.format("%-25s %-25d %-25d", "Age", player1.getAge(), player2.getAge()));
        System.out.println(String.format("%-25s %-25s %-25s", "Season", player1.getSeason(), player2.getSeason()));
        System.out.println(String.format("%-25s %-25s %-25s", "Position", player1.getPosition(), player2.getPosition()));
        System.out.println(String.format("%-25s %-25d %-25d", "Games Played", player1.getGamesPlayed(), player2.getGamesPlayed()));

        //These display the per game statistics rounded to one decimal place
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Points Per Game", player1.getPointsPerGame(), player2.getPointsPerGame()));
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Assists Per Game", player1.getAssistsPerGame(), player2.getAssistsPerGame()));
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Rebounds Per Game", player1.getReboundsPerGame(), player2.getReboundsPerGame()));
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Steals Per Game", player1.getStealsPerGame(), player2.getStealsPerGame()));
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Blocks Per Game", player1.getBlocksPerGame(), player2.getBlocksPerGame()));
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Turnovers Per Game", player1.getTurnoversPerGame(), player2.getTurnoversPerGame()));

        //Formatted percentages as strings to help keep the data output easy to read and consistent
        System.out.println(String.format("%-25s %-25s %-25s", "Field Goal Percentage",
                String.format("%.1f%%", player1.getFieldGoalPercentage() * 100),
                String.format("%.1f%%", player2.getFieldGoalPercentage() * 100)));

        System.out.println(String.format("%-25s %-25s %-25s", "Three Point Percentage",
                String.format("%.1f%%", player1.getThreePointPercentage() * 100),
                String.format("%.1f%%", player2.getThreePointPercentage() * 100)));

        System.out.println(String.format("%-25s %-25s %-25s", "Free Throw Percentage",
                String.format("%.1f%%", player1.getFreeThrowPercentage() * 100),
                String.format("%.1f%%", player2.getFreeThrowPercentage() * 100)));

    }

    //Returns the statistical value corresponding to the users selected category
    //Allows for the same sorting algorithm to be reused for all five categories instead of doing it separately
    public double getStatValue(Player player, String statChoice)
    {
        switch(statChoice)
        {
            case "1":
                return player.getPointsPerGame();

            case "2":
                return player.getAssistsPerGame();

            case "3":
                return player.getReboundsPerGame();

            case "4":
                return player.getStealsPerGame();

            case "5":
                return player.getBlocksPerGame();

            default:
                return -1;
        }
    }

    //This method is used to display league leaders and rank players from the highest to lowest in the stat category
    //Displays up to the top 10 league leaders for selected season and statistic
    public void displayLeagueLeaders(String statChoice)
    {
        //Creates a copy of the array containing only the loaded players so sorting does not change the order of original array
        Player[] sortedPlayers = new Player[playerCount];

        //copy the player in the same original array order
        for(int i = 0; i < playerCount; i++)
        {
            sortedPlayers[i] = players[i];
        }

        //Sorted players in descending order based on the statistic
        //Outer loop selects position, while inner for loop compares that player with the rest of the players in the array
        for(int i = 0; i < playerCount - 1; i++)
        {
            for(int j = i + 1; j < playerCount; j++)
            {
                //This is so that if a player later in the loop has a higher value, move that player into the current position
                if(getStatValue(sortedPlayers[j], statChoice) > getStatValue(sortedPlayers[i], statChoice))
                {
                    Player temp = sortedPlayers[i];
                    sortedPlayers[i] = sortedPlayers[j];
                    sortedPlayers[j] = temp;
                }
            }
        }

        //Display the leaderboard using fixed width column length to make it easier to read / understand
        System.out.println(String.format("%-10s %-25s %-10s %-10s", "Rank", "Player", "Team", "Value"));
        System.out.println("-------------------------------------------------------");

        //Displays only the top 10 players after sorting
        for(int i = 0; i < 10; i++)
        {
            System.out.println(String.format("%-10s %-25s %-10s %-10.1f", i + 1,
                    sortedPlayers[i].getName(), sortedPlayers[i].getTeam(),
                    getStatValue(sortedPlayers[i], statChoice)));
        }
    }
}
