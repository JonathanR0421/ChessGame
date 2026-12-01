package chess.phase3;

import chess.pieces.*;
import chess.position.Position;
import java.util.ArrayList;
import java.util.List;

/** Phase 3 game state, backed by the original board and piece rules. */
public final class ChessModel {
    private RulesBoard board = new RulesBoard();
    private final List<Move> history = new ArrayList<>();
    private Color turn = Color.WHITE;

    /** A completed move with enough data to restore a captured piece on undo. */
    public record Move(Piece piece, Piece captured, int fromRow, int fromCol, int toRow, int toCol) {
        /** @return human-readable algebraic squares for history display */
        public String description() {
            return pieceName(piece) + " " + square(fromRow, fromCol) + " → " + square(toRow, toCol)
                + (captured == null ? "" : "  × " + pieceName(captured));
        }
    }

    /** Set up all 32 pieces and reset the turn and history. */
    public void newGame() {
        board.setupStartingPosition();
        history.clear();
        turn = Color.WHITE;
    }

    public ChessModel() { newGame(); }

    /** @return piece occupying a board square, or null */
    public Piece pieceAt(int row, int col) { return board.getPiece(new Position(row, col)); }
    /** @return side to move */
    public Color turn() { return turn; }
    /** End on checkmate or stalemate. */
    public boolean isFinished() { return !board.hasLegalMove(turn); }
    public boolean isInCheck(Color color) { return board.isInCheck(color); }
    public boolean isCheckmate(Color color) { return board.isCheckmate(color); }
    /** @return copy of completed moves */
    public List<Move> history() { return List.copyOf(history); }

    /** @return error message, or null for a successful legal move. */
    public String move(int fromRow, int fromCol, int toRow, int toCol) {
        if (isFinished()) return "The game is over. Choose New Game to continue.";
        if (!valid(fromRow, fromCol) || !valid(toRow, toCol)) return "Invalid square.";
        Position from = new Position(fromRow, fromCol), to = new Position(toRow, toCol);
        Piece piece = board.getPiece(from), target = board.getPiece(to);
        String error = board.movePiece(from, to, turn);
        if (error != null) return error;
        history.add(new Move(piece, target, fromRow, fromCol, toRow, toCol));
        turn = turn.opposite();
        return null;
    }

    /** Undo the last move, restoring the captured piece and previous turn. */
    public boolean undo() {
        if (history.isEmpty()) return false;
        Move m = history.remove(history.size() - 1);
        board.undoMove(new Position(m.fromRow, m.fromCol), new Position(m.toRow, m.toCol), m.captured);
        turn = m.piece.getColor();
        return true;
    }

    /** @return compact text encoding for every square and the player to move */
    public String saveText() {
        StringBuilder out = new StringBuilder("CHESS_GUI_PHASE3_V1\n" + turn + "\n");
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = pieceAt(r, c);
                out.append(p == null ? ".." : p.getSymbol()).append(c == 7 ? '\n' : ' ');
            }
        }
        // Save full move history for Undo / Captured Pieces / history restoration.
        out.append("HISTORY ").append(history.size()).append('\n');
        for (Move m : history) {
            out.append(m.piece.getSymbol()).append(' ')
               .append(m.captured == null ? ".." : m.captured.getSymbol()).append(' ')
               .append(m.fromRow).append(' ').append(m.fromCol).append(' ')
               .append(m.toRow).append(' ').append(m.toCol).append('\n');
        }
        return out.toString();
    }

    /** Restore board, turn, and complete move history from a saved game. */
    public void loadText(String text) {
        if (text == null) throw new IllegalArgumentException("Missing save data.");
        String[] lines = text.strip().split("\\R");
        if (lines.length < 11 || !lines[0].equals("CHESS_GUI_PHASE3_V1"))
            throw new IllegalArgumentException("Not a supported Phase 3 save file.");
        // Replay history to validate legality and reconstruct actual piece identities.
        ChessModel replay = new ChessModel();
        try {
            String[] head = lines[10].split(" ");
            if (head.length != 2 || !head[0].equals("HISTORY")) throw new IllegalArgumentException("Missing history.");
            int count = Integer.parseInt(head[1]);
            if (count < 0 || count > 100000 || count != lines.length - 11)
                throw new IllegalArgumentException("Invalid history count.");
            for (int i = 0; i < count; i++) {
                String[] t = lines[11+i].split("\\s+");
                if (t.length != 6) throw new IllegalArgumentException("Invalid saved move.");
                int fr = Integer.parseInt(t[2]), fc = Integer.parseInt(t[3]);
                int tr = Integer.parseInt(t[4]), tc = Integer.parseInt(t[5]);
                if (!valid(fr, fc) || !valid(tr, tc)) throw new IllegalArgumentException("Invalid coordinates.");
                if (replay.move(fr, fc, tr, tc) != null) throw new IllegalArgumentException("Illegal saved move.");
            }
            if (!replay.saveText().strip().equals(String.join("\n", lines)))
                throw new IllegalArgumentException("Save board or history does not match legal moves.");
        } catch (NumberFormatException e) { throw new IllegalArgumentException("Invalid saved number.", e); }
        board = replay.board;
        turn = replay.turn;
        history.clear(); history.addAll(replay.history);
    }

    private static boolean valid(int r, int c) { return r >= 0 && r < 8 && c >= 0 && c < 8; }
    /** @return e.g., E2 */
    public static String square(int r, int c) { return "" + (char) ('A' + c) + (8 - r); }
    /** @return English name of the color */
    public static String name(Color c) { return c == Color.WHITE ? "White" : "Black"; }
    /** @return descriptive name of a Phase 1 piece */
    public static String pieceName(Piece p) {
        if (p == null) return "";
        String type = switch (p.getSymbol().charAt(1)) {
            case 'p' -> "Pawn"; case 'R' -> "Rook"; case 'N' -> "Knight";
            case 'B' -> "Bishop"; case 'Q' -> "Queen"; default -> "King";
        };
        return name(p.getColor()) + " " + type;
    }
}
