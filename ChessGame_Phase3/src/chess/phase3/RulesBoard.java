package chess.phase3;

import chess.board.Board;
import chess.pieces.*;
import chess.position.Position;

/** Phase 3 rules layered on the original Phase 1 board and pieces. */
public final class RulesBoard extends Board {
    /** A king is attacked if an opposing piece can reach its occupied square. */
    public boolean isInCheck(Color color) {
        Position king = null;
        for (Piece[] row : squares) for (Piece p : row)
            if (p instanceof King && p.getColor() == color) king = p.getPosition();
        if (king == null) throw new IllegalStateException("Missing king.");
        for (Piece[] row : squares) for (Piece p : row)
            if (p != null && p.getColor() != color && p.possibleMoves(this).contains(king))
                return true;
        return false;
    }

    /** Simulate a move, then restore both board squares and piece position. */
    public boolean isLegalMove(Position from, Position to, Color color) {
        Piece moving = getPiece(from), target = getPiece(to);
        if (from.equals(to) || moving == null || moving.getColor() != color
                || target instanceof King || (target != null && target.getColor() == color)
                || !moving.possibleMoves(this).contains(to)) return false;
        put(from, null);
        put(to, moving);
        try {
            return !isInCheck(color);
        } finally {
            put(to, target);
            put(from, moving);
        }
    }

    public boolean hasLegalMove(Color color) {
        for (int r = 0; r < 8; r++) for (int c = 0; c < 8; c++) {
            Position from = new Position(r, c);
            Piece piece = getPiece(from);
            if (piece == null || piece.getColor() != color) continue;
            for (Position to : piece.possibleMoves(this))
                if (isLegalMove(from, to, color)) return true;
        }
        return false;
    }

    public boolean isCheckmate(Color color) {
        return isInCheck(color) && !hasLegalMove(color);
    }

    @Override public String movePiece(Position from, Position to, Color color) {
        if (!isLegalMove(from, to, color)) return "Illegal move.";
        return super.movePiece(from, to, color);
    }

    /** Restore a completed move, including its captured piece if any. */
    void undoMove(Position from, Position to, Piece captured) {
        Piece moving = getPiece(to);
        put(from, moving);
        put(to, captured);
        if (captured != null) capturedPieces.remove(capturedPieces.size() - 1);
    }

    private void put(Position pos, Piece piece) {
        squares[pos.getRow()][pos.getColumn()] = piece;
        if (piece != null) piece.setPosition(pos);
    }
}
