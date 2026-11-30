# Project Name : NBA-Stats-Project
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

## Tech Stack
- **Language:** Java
- **Libraries:** 
    - Scanner: Receives user input through the terminal
    - BufferedReader and FileReader: Read player statistics from CSV files.
    
- **Data Structures:** Arrays and Player objects used to store and manage player statistics.
- **Data Storage:** Two CSV files containing NBA player statistics from the 2024 - 25 and 2025 - 26 seasons, stored in the data folder.
- **External tools:** Git, GitHub, IntelliJ
- **IDE:** IntelliJ

- This project uses the standard Java libraries and does not need anything external








## Setup
- Download and install IntelliJ.
- Clone the GitHub repository and open the project in IntelliJ.
- Make sure the NBA statistics CSV file is in the data folder.
- Run the main Java file to start the program.

## Usage

- Select an option from the menu.
- Enter a player to view their statistics.
- Choose the comparison option and enter two player names to compare their stats.
- View the results and return to the menu or exit.

## Roadmap

Compare stats from across multiple seasons 
Display league leaders in various stats
Compare overall team statistics

## Author

Krishna Autade 
https://github.com/

How It Works: 
![System diagram](sys_diagram.png)
