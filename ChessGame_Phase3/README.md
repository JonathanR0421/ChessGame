
# Chess Game – Phase 3

## Project Overview

This project is a Java-based chess application developed
for CS 3354 – Object-Oriented Design and Programming
at Texas State University.

Phase 3 integrates the chess backend from Phase 1 with
the Java Swing graphical user interface from Phase 2.

The application allows two players to play chess locally
while enforcing legal piece movement, alternating turns,
king safety, check, checkmate, and stalemate.

## Application Preview

![Phase 3 Chess Game](docs/chess-preview.png)

## Implemented Features

### Chess Gameplay

- Standard 8x8 chessboard with 32 starting pieces
- Two-player local gameplay
- Legal movement for all six chess piece types
- Alternating player turns
- Piece captures
- Illegal move prevention
- King safety enforcement
- Check detection
- Checkmate detection
- Stalemate detection
- Prevention of king captures
- Game-over detection

### Graphical User Interface

- Interactive Java Swing chessboard
- Click-to-move controls
- Drag-and-drop controls
- Selected piece highlighting
- Red highlighting for kings in check
- Current player and game status indicators
- Checkmate winner notification
- Move history display
- Captured pieces display
- Customizable board colors
- Customizable piece styles
- Adjustable board size

### Game Management

- Start a new game
- Undo previous moves
- Save game progress
- Load previously saved games
- Restore game history

## Technologies Used

- Java 21
- Java Swing
- Object-Oriented Programming
- Git and GitHub
- Visual Studio Code
- Windows PowerShell

## System Requirements

- Java Development Kit (JDK) 21 or newer
- Windows operating system for the provided batch script
- Git (optional, for cloning the repository)

Verify your Java installation:

    java -version
    javac -version

## Installation and Execution

### Step 1: Clone the repository

    git clone https://github.com/JonathanR0421/ChessGame.git

### Step 2: Open the project directory

    cd ChessGame

### Step 3: Compile and launch the application

From the repository root, run:

    .\ChessGame_Phase3\run.bat

The batch file automatically compiles the required Java
source files and launches the graphical interface.

No external Java libraries are required.

## How to Play

1. Start the application.
2. White makes the first move.
3. Select a piece and click its destination square,
   or drag the piece to its destination.
4. Players alternate turns after successful moves.
5. Illegal moves are rejected without changing the
   board or current player's turn.
6. A threatened king is highlighted in red.
7. The game ends when checkmate or stalemate occurs.
8. Use the Game menu to start, save, or load a game.

## Project Architecture

### UML Class Diagram

![Phase 3 UML Class Diagram](docs/Phase3_UML.png)

[View the full UML diagram (PDF)](docs/Phase3_UML.pdf)

Phase 3 uses a controller-based architecture to separate
the graphical interface from the chess rules.

    ChessWindow
         |
         v
    GameController
         |
         v
    ChessModel
         |
         v
    RulesBoard
         |
         v
    Phase 1 Board and Piece Classes

### Class Responsibilities

| Class | Responsibility |
|---|---|
| ChessWindow | Displays the GUI and handles player input. |
| GameController | Connects the GUI to the chess model. |
| ChessModel | Manages turns, moves, history, and game state. |
| RulesBoard | Validates moves and enforces chess rules. |
| Board | Provides the original chessboard structure. |
| Piece | Defines shared chess piece behavior. |
| Position | Represents a location on the chessboard. |
| Color | Represents the two player colors. |

## Object-Oriented Design Principles

### Encapsulation

Game state and chess operations are managed through
dedicated classes and accessed through defined methods.

### Inheritance

The individual chess pieces inherit shared behavior
from the Piece class. RulesBoard extends the original
Phase 1 Board class.

### Polymorphism

Individual chess pieces provide their own movement
behavior through their possibleMoves implementations.

### Abstraction

GameController provides the graphical interface with
game operations without requiring the GUI to directly
implement chess rules.

### Separation of Responsibilities

The graphical interface, game controller, game state,
and chess rules are organized into separate classes
to improve readability and maintainability.

## Project Structure

    ChessGame/
    |
    |-- ChessGame_Phase1/
    |   `-- src/
    |
    |-- ChessGame_Phase2/
    |
    `-- ChessGame_Phase3/
        |-- src/
        |   `-- chess/
        |       `-- phase3/
        |           |-- ChessWindow.java
        |           |-- GameController.java
        |           |-- ChessModel.java
        |           `-- RulesBoard.java
        |
        |-- tests/
        |   `-- BackendTest.java
        |
        |-- docs/
        |   |-- AI_USAGE_LOG.md
        |   |-- BACKEND_NOTES.md
        |   |-- GUI_INTEGRATION_PLAN.md
        |   `-- chess-preview.png
        |
        |-- .gitignore
        |-- README.md
        `-- run.bat

## Testing

The project includes standalone automated backend
regression tests.

### Automated Test Coverage

- Initial board configuration
- Legal piece movement
- Illegal move rejection
- Turn enforcement
- Piece captures
- Check detection
- Checkmate detection
- King safety
- Undo functionality
- Save and load functionality
- Game reset functionality

### Running the Automated Tests

From the repository root in PowerShell:

    javac -encoding UTF-8 -d ChessGame_Phase3/out -sourcepath 'ChessGame_Phase1/src;ChessGame_Phase3/src' ChessGame_Phase3/src/chess/phase3/ChessWindow.java ChessGame_Phase3/tests/BackendTest.java

    java -cp ChessGame_Phase3/out BackendTest

Previous automated test result:

    PASS: 71 assertions

### Manual Testing

Manual integration testing includes normal gameplay,
illegal move rejection, check warnings, king
highlighting, checkmate notifications, and game-over
behavior.

Additional regression testing includes drag-and-drop,
undo, save/load, move history, and GUI settings.

## Known Limitations

The following advanced chess features are not
currently implemented:

- Castling
- En passant
- Pawn promotion
- Threefold repetition
- Fifty-move rule
- Insufficient material draw detection
- Computer-controlled opponents
- Online multiplayer

Phase 2 save files are not compatible with Phase 3
because Phase 2 did not enforce all chess movement rules.

## Team Contributions

### JonathanR0421

- Phase 3 graphical user interface development
- GameController architecture
- GUI and backend communication
- Check status notifications
- King-in-check highlighting
- Checkmate winner notifications
- Build script configuration
- Integration testing
- Project documentation

### ishark8

- Phase 3 chess backend development
- Legal move validation
- King safety enforcement
- Check and checkmate detection
- Stalemate detection
- Integration with Phase 1 chess classes
- Automated backend regression tests
- Backend documentation

## Development Workflow

The project was developed collaboratively using
separate GitHub feature branches.

- feature/JonathanR0421-phase3-gui
- feature/ishark8-phase3-backend
- feature/phase3-integration

The GUI and backend were developed independently
before being combined into an integration branch
for testing and final development.

## AI Assistance

ChatGPT was used during development to assist with
project organization, implementation, debugging,
object-oriented design, and testing.

Additional information about AI-assisted development
is available in the following documents:

- [GUI AI Usage Log](docs/AI_USAGE_LOG.md)
- [Backend Development Notes](docs/BACKEND_NOTES.md)
- [GUI Integration Plan](docs/GUI_INTEGRATION_PLAN.md)

## Course Information

- University: Texas State University
- Course: CS 3354
- Object-Oriented Design and Programming
- Project: Chess Game – Phase 3
- Semester: Fall 2026
