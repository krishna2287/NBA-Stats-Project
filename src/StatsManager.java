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
}
