
# Phase 3 GUI Integration Plan

## 1. Existing Phase 2 GUI Features

The following features will be preserved:

- 8x8 chessboard display
- Chess piece graphics
- Click-to-move controls
- Drag-and-drop movement
- Board color themes
- Chess piece appearance settings
- Adjustable board size
- Move history display
- Captured pieces display
- New Game menu
- Save and Load options
- Undo button, if supported by the backend

## 2. Phase 3 Architecture

ChessWindow.java
    |
    v
GameController.java
    |
    v
Phase 1 Game.java and Board.java
    |
    v
Chess Piece Classes

## 3. GUI Responsibilities

ChessWindow.java will:

- Display the chessboard and pieces.
- Handle mouse clicks and dragging.
- Display whose turn it is.
- Display move errors.
- Highlight the selected square.
- Display check and checkmate messages.
- Announce the winner.
- Refresh the board after successful moves.

## 4. GameController Responsibilities

GameController.java will:

- Communicate with the Phase 1 backend.
- Retrieve pieces from the board.
- Retrieve the current player's turn.
- Submit attempted moves.
- Check whether a player is in check.
- Check whether a player is checkmated.
- Determine whether the game has ended.
- Start a new game.

## 5. Phase 2 Changes

ChessModel.java will no longer be the authoritative source of board state.

The Phase 1 backend will control the actual chess game.

ChessWindow.java will communicate with the backend through GameController.java.

## 6. Integration Testing

The completed application will be tested for:

- Legal piece movement
- Illegal piece movement
- Capturing pieces
- Alternating turns
- Preventing moves that leave the king in check
- Detecting check
- Detecting checkmate
- Displaying the winner
- Starting a new game
