
package chess.phase3;

import chess.pieces.Piece;
import chess.pieces.Color;
import chess.position.Position;
import java.util.List;

/**
 * Connects the graphical interface to the chess backend.
 * Temporarily uses the Phase 2 ChessModel until the
 * Phase 3 backend is completed.
 */
public class GameController {

    private final ChessModel model;

    // Initialize the temporary chess model.
    public GameController() {
        model = new ChessModel();
    }

    // Return the piece occupying a given position.
    public Piece getPieceAt(Position position) {
        return model.pieceAt(
            position.getRow(),
            position.getColumn()
        );
    }

    // Return the current player's color.
    public Color getCurrentTurn() {
        return model.turn();
    }

    // Attempt a move and return whether it succeeded.
    public boolean tryMove(Position from, Position to) {
        return model.move(
            from.getRow(),
            from.getColumn(),
            to.getRow(),
            to.getColumn()
        ) == null;
    }

    // Determines whether the specified player is in check.
    public boolean isInCheck(Color color) {
        // TODO: Connect to Phase 1 backend.
        return false;
    }

    // Determines whether the specified player is checkmated.
    public boolean isCheckmate(Color color) {
        // TODO: Connect to Phase 1 backend.
        return false;
    }

    // Check whether the game has ended.
    public boolean isGameOver() {
        return model.isFinished();
    }

    // Reset the chessboard.
    public void newGame() {
        model.newGame();
    }

    // Return the move history.
    public List<ChessModel.Move> history() {
        return model.history();
    }

    // Undo the previous move.
    public boolean undo() {
        return model.undo();
    }

    // Return the saved game data.
    public String saveText() {
        return model.saveText();
    }

    // Load previously saved game data.
    public void loadText(String text) {
        model.loadText(text);
    }
}
