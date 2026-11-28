import java.io.*;

public class StatsManager
{
    private Player[] players;
    private int playerCount;

    public StatsManager()
    {
        players = new Player[1500];
        playerCount = 0;
    }

    public void loadPlayers(String filename)
    {
        try(BufferedReader br = new BufferedReader(new FileReader(filename)))
        {
            br.readLine();
            String line;

            while((line = br.readLine()) != null)
            {
               String[] parts = line.split(",", -1);

               if(parts.length != 15)
               {
                   System.out.println("Does not contain 15 valid data columns");
                   continue;
               }

               if(playerCount >= players.length)
               {
                   System.out.println("Array is full");
                   break;
               }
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

                       //Double.parseDouble(parts[15]),
               );

               players[playerCount] = player;
               playerCount++;
            }

            System.out.println("Players loaded: " + playerCount);

        }
        catch (IOException e)
        {
            System.out.println("File reading error: " + filename);
        }

        catch(NumberFormatException e)
        {
            System.out.println("Invalid numerical data");
        }
    }

    public Player searchPlayer(String name)
    {
        for(int i = 0; i < playerCount; i++)
        {
            if(players[i].getName().equalsIgnoreCase(name))
            {
                return players[i];
            }
        }

        return null;
    }

    public void displayPlayerStats(Player player)
    {
        System.out.println("Player: " + player.getName());
        System.out.println("Season: " + player.getSeason());
        System.out.println("Team: " + player.getTeam());
        System.out.println("Position: " + player.getPosition());
        System.out.println("Age: " + player.getAge());
        System.out.println("Games Played: " + player.getGamesPlayed());
        System.out.println(String.format("Points Per Game: %.1f", player.getPointsPerGame()));
        System.out.println(String.format("Assists Per Game: %.1f", player.getAssistsPerGame()));
        System.out.println(String.format("Rebounds Per Game: %.1f", player.getReboundsPerGame()));
        System.out.println(String.format("Steals Per Game: %.1f", player.getStealsPerGame()));
        System.out.println(String.format("Blocks Per Game: %.1f", player.getBlocksPerGame()));
        System.out.println(String.format("Turnovers Per Game: %.1f", player.getTurnoversPerGame()));

        System.out.println(String.format("Field Goal Percentage: %.1f%%", player.getFieldGoalPercentage() * 100));
        System.out.println(String.format("Three Point Percentage: %.1f%%", player.getThreePointPercentage() * 100));
        System.out.println(String.format("Free Throw Percentage: %.1f%%", player.getFreeThrowPercentage() * 100));


    }

    public void comparePlayers(Player player1, Player player2)
    {
        System.out.println(String.format("%-25s %-25s %-25s", "Statistic", player1.getName(), player2.getName()));
        System.out.println("-----------------------------------------------------------------");

        System.out.println(String.format("%-25s %-25s %-25s", "Team", player1.getTeam(), player2.getTeam()));
        System.out.println(String.format("%-25s %-25d %-25d", "Age", player1.getAge(), player2.getAge()));

        System.out.println(String.format("%-25s %-25s %-25s", "Season", player1.getSeason(), player2.getSeason()));
        System.out.println(String.format("%-25s %-25s %-25s", "Position", player1.getPosition(), player2.getPosition()));
        System.out.println(String.format("%-25s %-25d %-25d", "Games Played", player1.getGamesPlayed(), player2.getGamesPlayed()));

        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Points Per Game", player1.getPointsPerGame(), player2.getPointsPerGame()));
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Assists Per Game", player1.getAssistsPerGame(), player2.getAssistsPerGame()));
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Rebounds Per Game", player1.getReboundsPerGame(), player2.getReboundsPerGame()));
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Steals Per Game", player1.getStealsPerGame(), player2.getStealsPerGame()));
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Blocks Per Game", player1.getBlocksPerGame(), player2.getBlocksPerGame()));
        System.out.println(String.format("%-25s %-25.1f %-25.1f", "Turnovers Per Game", player1.getTurnoversPerGame(), player2.getTurnoversPerGame()));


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

    public void displayLeagueLeaders(String statChoice)
    {
        Player[] sortedPlayers = new Player[playerCount];

        for(int i = 0; i < playerCount; i++)
        {
            sortedPlayers[i] = players[i];
        }

        for(int i = 0; i < playerCount - 1; i++)
        {
            for(int j = i + 1; j < playerCount; j++)
            {
                if(getStatValue(sortedPlayers[j], statChoice) > getStatValue(sortedPlayers[i], statChoice))
                {
                    Player temp = sortedPlayers[i];
                    sortedPlayers[i] = sortedPlayers[j];
                    sortedPlayers[j] = temp;
                }
            }
        }

        System.out.println(String.format("%-10s %-25s %-10s %-10s", "Rank", "Player", "Team", "Value"));
        System.out.println("-------------------------------------------------------");

        for(int i = 0; i < 10; i++)
        {
            System.out.println(String.format("%-10s %-25s %-10s %-10.1f", i + 1,
                    sortedPlayers[i].getName(), sortedPlayers[i].getTeam(),
                    getStatValue(sortedPlayers[i], statChoice)));
        }
    }
}
