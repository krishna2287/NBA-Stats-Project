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
}
