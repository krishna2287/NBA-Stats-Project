public class Player
{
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

    public double getStealsPerGame()
    {
        return (double) steals / gamesPlayed;
    }

    public double getBlocksPerGame()
    {
        return (double) blocks / gamesPlayed;
    }

    public double getTurnoversPerGame()
    {
        return (double)turnovers / gamesPlayed;
    }

}