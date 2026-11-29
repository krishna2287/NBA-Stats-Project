/*
This class stores a players information and statistics for a specific NBA season.
It also provides the getter methods and calculates per game statistics for specific stats.
 */

public class Player
{
    //Creates all the instance data that is required for each statistic
    private String season;
    private String name;
    private String team;
    private String position;

    private int age;
    private int gamesPlayed;
    private int steals;
    private int blocks;
    private int turnovers;

    private double fieldGoalPercentage;
    private double threePointPercentage;
    private double freeThrowPercentage;
    private double pointsPerGame;
    private double reboundsPerGame;
    private double assistsPerGame;

    //Initializes a player using the information from the CSV dataset
    public Player(String season, String name, String team, String position,
    int age, int gamesPlayed, int steals, int blocks, int turnovers,
    double fieldGoalPercentage, double threePointPercentage, double freeThrowPercentage,
    double pointsPerGame, double reboundsPerGame, double assistsPerGame)
    {
        this.season = season;
        this.name = name;
        this.team = team;
        this.position = position;
        this.age = age;
        this.gamesPlayed = gamesPlayed;
        this.steals = steals;
        this.blocks = blocks;
        this.turnovers = turnovers;
        this.fieldGoalPercentage = fieldGoalPercentage;
        this.threePointPercentage = threePointPercentage;
        this.freeThrowPercentage = freeThrowPercentage;
        this.pointsPerGame = pointsPerGame;
        this.reboundsPerGame = reboundsPerGame;
        this.assistsPerGame = assistsPerGame;
    }

    //getter methods for all the statistics that do not require per game conversions
    public int getSteals() {
        return steals;
    }

    public String getSeason() {
        return season;
    }

    public String getName() {
        return name;
    }

    public String getTeam() {
        return team;
    }

    public String getPosition() {
        return position;
    }

    public int getAge() {
        return age;
    }

    public int getGamesPlayed() {
        return gamesPlayed;
    }

    public int getBlocks() {
        return blocks;
    }

    public int getTurnovers() {
        return turnovers;
    }

    public double getFieldGoalPercentage() {
        return fieldGoalPercentage;
    }

    public double getThreePointPercentage() {
        return threePointPercentage;
    }

    public double getFreeThrowPercentage() {
        return freeThrowPercentage;
    }

    public double getPointsPerGame() {
        return pointsPerGame;
    }

    public double getReboundsPerGame() {
        return reboundsPerGame;
    }

    public double getAssistsPerGame() {
        return assistsPerGame;
    }

    //The remaining functions convert season totals into per game averages using the number of games played.
    //Function returns 0 if no games were played to avoid potential division by zero.
    public double getStealsPerGame()
    {
        if(gamesPlayed == 0)
        {
            return 0;
        }
        return (double) steals / gamesPlayed;
    }

    public double getBlocksPerGame()
    {
        if(gamesPlayed == 0)
        {
            return 0;
        }
        return (double) blocks / gamesPlayed;
    }

    public double getTurnoversPerGame()
    {
        if(gamesPlayed == 0)
        {
            return 0;
        }
        return (double) turnovers / gamesPlayed;
    }

}