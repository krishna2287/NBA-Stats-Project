# Project Name : NBA-Stats-Central
A Java terminal based project that allows users to search for NBA players, compare player statistics within and across seasons, and view league leaders from the 2024 - 25 and 2025 - 26 NBA seasons.

## The Problem
Searching for NBA player statistics and comparing players across different seasons can be time consuming, especially when navigating through multiple websites or large datasets. Another issue is that it takes a long time to identify specific and important trends among the players. The goal of this project is to provide a simple and organized way for users to search for players, compare their performances, identify changes and trends across seasons, and also view the top performing players in various statistical categories through a single application that is quick and simple.

## MVP Scope
The minimum viable product consists of the three main features that are in the "DO" quadrant of the Eisenhower matrix. These consist of the following :
  - Read NBA player statistics from CSV files and store the data.
  - Search for individual NBA players and display their statistics.
  - Compare the statistics of two NBA players side by side.

After finishing the components of the MVP, I also implemented two additional features from the "Schedule" quadrant. These consist of the following : 
  - Compare player statistics across multiple NBA seasons.
  - Display the top 10 league leaders in five statistical categories.

## How It Works
- When the program/application runs, it loads the NBA player statistics from two CSV files containing data from the 2024 - 25 and 2025 - 26 NBA seasons.
- The data for each player is stored in a Player object, and separate StatsManager objects are used to manage the data for each corresponding season.
- The Main class displays an interactive menu that allows users to choose from five options :
    1. Search for a player in a selected season and display stats
    2. Compare two players within the same season
    3. Compare the same player or two different players across seasons
    4. Display the top 10 league leaders in points, assists, rebounds, steals, or blocks per game
    5. Exit the application
      
- The StatsManager class handles loading data, searching for players, displaying statistics, comparing players, and sorting players for the league leader rankings.
- The application validates user input and also displays error messages when invalid choices are entered or players cannot be found.
- After each operation, the application returns to the main menu until the user chooses to exit

### System Diagram
![System Diagram](docs/sys_diagram.png)

## Tech Stack
- **Language:** Java
- **Libraries:** 
    - Scanner: Receives user input through the terminal
    - BufferedReader and FileReader: Read player statistics from CSV files.
    
- **Data Structures:** Arrays and Player objects used to store and manage player statistics.
- **Data Storage:** Two CSV files containing NBA player statistics from the 2024 - 25 and 2025 - 26 seasons, stored in the data folder.
- **Data Source:** BoxScore Lab (Used 2024-25-player-season-totals.csv and 2025-26-player-season-totals.csv)
- **External tools:** Git, GitHub, IntelliJ
- **IDE:** IntelliJ

- This project uses the standard Java libraries and does not need anything external


## Setup and Instructions

### Prerequisites
- Git
- Java Development Kit (JDK)...should be installed and added to the system PATH
- IntelliJ

Verify that Java is correct by running `java -version` and `javac -version` in terminal.

### Step 1: Clone Repository

```bash
git clone https://github.com/krishna2287/NBA-Stats-Project.git
```

### Step 2: Go to Project Directory

```bash
cd NBA-Stats-Project
```

### Step 3: Compile Java Files

```bash
javac -d out src/Player.java src/StatsManager.java src/Main.java
```

### Step 4: Run Application

```bash
java -cp out Main
```

The application will automatically load the NBA season datasets from the data folder and display the menu.

### Instructions if IntelliJ is Installed

1. Open IntelliJ.
2. Open NBA-Stats-Project folder.
3. Open Main.java inside the src folder.
4. Run Main.java

## Usage

Once the program is running, the user can select one of the following options from the main menu:

1. **Search For Player**
   - In this option, the user selects a season and enters a player's name to display their statistics.
2. **Compare Two Players In Same Season**
   - In this option, the user selects a season and compares two players side by side.
3. **Compare Two Players Across Seasons**
   - In this option, the user compares the same player or two different players across the two NBA seasons.
4. **Display League Leaders**
   - In this option, the user selects a season and statistical category to display the top 10 players.
5. **Exit**
   - This option closes the application.

After completing an operation, the user is directed back to the main menu unless they choose to exit.

## Example Input / Output

### Example 1: Player Search

In this example, the user searches for LeBron James in the 2024-25 NBA season.

**Input:**

- Menu Choice: 1
- Season Choice: 1 (2024-25)
- Player Name: LeBron James

**Output:**

```text
Player: LeBron James
Season: 2024-25
Team: LAL
Position: F
Age: 40
Games Played: 70
Points Per Game: 24.4
Assists Per Game: 8.2
Rebounds Per Game: 7.8
Steals Per Game: 1.0
Blocks Per Game: 0.6
Turnovers Per Game: 3.7
Field Goal Percentage: 51.3%
Three Point Percentage: 37.6%
Free Throw Percentage: 78.2%
```

### Example 2: Cross-Season Comparison

In this example, the user compares Stephen Curry statistics from 2024-25 to Kevin Durant statistics from 2025-26.

**Input:**

- Menu Choice: 3
- Player Name for 2024-25: Stephen Curry
- Player Name for 2025-26: Kevin Durant

**Output:**

```text
Statistic                 Stephen Curry             Kevin Durant             
-----------------------------------------------------------------
Team                      GSW                       HOU                      
Age                       37                        37                       
Season                    2024-25                   2025-26                  
Position                  G                         F                        
Games Played              70                        78                       
Points Per Game           24.5                      26.0                     
Assists Per Game          6.0                       4.8                      
Rebounds Per Game         4.4                       5.5                      
Steals Per Game           1.1                       0.8                      
Blocks Per Game           0.4                       0.9                      
Turnovers Per Game        2.9                       3.2                      
Field Goal Percentage     44.8%                     52.0%                    
Three Point Percentage    39.7%                     41.3%                    
Free Throw Percentage     93.3%                     87.4%
```

### Example 3: League Leaders

In this example, the user displays the top 10 players ranked by points per game during the 2025-26 NBA season.

**Input:**

- Menu Choice: 4
- Season Choice: 2 (2025-26)
- Statistic Choice: 1 (Points Per Game)

**Output:**

```text
Rank       Player                    Team       Value     
-------------------------------------------------------
1          Luka Doncic               LAL        33.5      
2          Shai Gilgeous-Alexander   OKC        31.1      
3          Anthony Edwards           MIN        28.8      
4          Jaylen Brown              BOS        28.7      
5          Tyrese Maxey              PHI        28.3      
6          Kawhi Leonard             LAC        27.9      
7          Donovan Mitchell          CLE        27.9      
8          Nikola Jokic              DEN        27.7      
9          Giannis Antetokounmpo     MIL        27.6      
10         Joel Embiid               PHI        26.9
```

## Roadmap

### Completed Milestones for MVP

- [x] Set up GitHub repository and create new Java project in IntelliJ.
- [x] Found and downloaded NBA player statistics into CSV files.
- [x] Created a Java class to store player information and statistics.
- [x] Read CSV files and stored player statistics in arrays.
- [x] Created an interactive menu for user selections.
- [x] Implemented player search and displayed individual statistics.
- [x] Implemented side-by-side player comparisons.
- [x] Tested to make sure all parts of the MVP work.

### Additional Features (From Schedule Quadrant)

- [x] Allowed users to compare player statistics across both NBA seasons.
- [x] Allowed users to display the top 10 league leaders in five statistical categories.
- [ ] Compare overall team statistics (future enhancement).

### Steps Taken After Finishing Coding

- [x] Ran the program multiple times, checking for potential edge cases.
- [x] Added important comments throughout the code.
- [x] Tested all features and code before the final code commit.
- [x] Finalized README.
- [x] Updated system diagram.
- [x] Test application from repository clone.
- [x] Record project demo video.

## Demo
[Watch the NBA Stats Project Video Walkthrough](https://www.youtube.com/watch?v=Uxp48YIgqyc)



## Author

Krishna Autade

GitHub: [krishna2287](https://github.com/krishna2287)
