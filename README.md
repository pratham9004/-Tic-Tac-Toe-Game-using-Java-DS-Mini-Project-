# Tic-Tac-Toe Game using Java (DS Mini Project)

## 1. Project Title
**Tic-Tac-Toe Game using Java** – A mini project demonstrating Data Structures and Algorithms concepts in a real-world interactive application.

---

## 2. Problem Statement
The objective of this project is to design and implement a Tic-Tac-Toe game using Java that allows two players to play turn-by-turn in an interactive graphical environment.  

The system should:
- Manage player turns correctly.
- Validate moves and prevent invalid inputs.
- Detect winning or draw conditions.
- Maintain player scores.
- Provide additional features such as **undo functionality**.

The project applies **Data Structures and Algorithms (DSA)** concepts practically.

---

## 3. Data Structures Used
- **2D Array**: Represents the 3×3 Tic-Tac-Toe board and stores the state of each cell (`X`, `O`, or empty).  
- **Stack**: Implements **Undo** functionality, storing the history of moves in LIFO order.  
- **ArrayList**: Maintains a complete move history for reference.  
- **HashMap**: Stores and updates player scores efficiently.  
- **Linear Search**: Checks winning conditions across rows, columns, and diagonals.

---

## 4. Objectives
- Apply core data structure concepts in a practical project.
- Design a GUI-based Java application using **Swing**.
- Implement turn-based game logic.
- Provide undo functionality using **Stack**.
- Maintain player scores using **HashMap**.
- Enhance logical thinking and problem-solving skills.
- Develop a mini project suitable for academic practical submission.

---

## 5. Project File Structure

| File Name | Description |
|-----------|-------------|
| `Main.java` | Entry point of the application; launches the GUI using Swing’s Event Dispatch Thread. |
| `TicTacToeUI.java` | Main user interface and game controller; handles button clicks, player turns, undo, restart, and UI updates. |
| `Player.java` | Represents a player; stores player name and symbol (`X` or `O`). |
| `GameBoard.java` | Manages the Tic-Tac-Toe board; validates moves and checks win/draw conditions. |
| `Move.java` | Represents a single move; stores row, column, and player symbol; used by Stack and ArrayList. |
| `UndoStack.java` | Implements undo functionality; uses Stack to revert moves and maintains move history using ArrayList. |
| `ScoreManager.java` | Manages player scores using HashMap; provides leaderboard functionality. |
| `TODO.md` | Notes for UI improvements and future enhancements. |

---

## 6. Screenshots
*(Attach screenshots in your repository under `/screenshots` folder)*  

Suggested screenshots:
- Game start screen (player name input)
- Main game board
- Winning state highlight
- Undo button functionality
- Scoreboard display

---

## 7. Features
- Two-player interactive Tic-Tac-Toe game
- GUI-based interface with dark theme and hover effects
- Undo functionality to revert the last move
- Automatic detection of wins, draws, and invalid moves
- Player score tracking with leaderboard

---

## 8. Conclusion
The **Tic-Tac-Toe project** demonstrates the practical use of data structures like arrays, stacks, hash maps, and lists in a real-time application.  

It provides:
- Interactive GUI
- Accurate game logic
- Undo and scoring features  

This project strengthened Java programming skills and understanding of DSA concepts applied in software development.

---

## 9. How to Run
1. Clone the repository:  
   ```bash
   git clone <your-repo-url>

 Option 2: Using Visual Studio Code (VS Code)

  Clone the repository:
      ```bash

     git clone <your-repo-url>


Open the project folder in VS Code.

Install the following extensions if not already installed:

Java Extension Pack (includes Language Support for Java, Debugger, Maven, etc.)

Make sure Java JDK is installed and configured in your system PATH.

Open Main.java.

Click Run (or right-click → Run Java) to start the game.

Enter player names and start playing!

💡 Tip: You can also run the project from terminal:

    cd <project-folder>
    javac *.java
    java Main


This will compile all .java files and launch the game in a console window (GUI will appear if using Swing).
