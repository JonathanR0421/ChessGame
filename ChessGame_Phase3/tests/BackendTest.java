import chess.phase3.GameController;
import chess.pieces.*;
import chess.position.Position;

/** Standalone regression tests; no external libraries required. */
public class BackendTest {
    private static int checks;
    private static Position pos(String s) { return Position.fromChessNotation(s); }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
        checks++;
    }
    private static void move(GameController g, String a, String b) {
        check(g.tryMove(pos(a), pos(b)), "Expected legal: " + a + " " + b);
    }
    private static void reject(GameController g, String a, String b) {
        String before = g.saveText();
        check(!g.tryMove(pos(a), pos(b)), "Expected illegal: " + a + " " + b);
        check(before.equals(g.saveText()), "Rejected move changed state");
    }
    public static void main(String[] args) {
        GameController g = new GameController();
        check(g.getCurrentTurn() == Color.WHITE, "White starts");
        int pieces = 0;
        for (int r=0;r<8;r++) for(int c=0;c<8;c++) if(g.getPieceAt(new Position(r,c))!=null) pieces++;
        check(pieces == 32, "Starting board");
        reject(g,"E7","E5"); reject(g,"A1","A4"); reject(g,"C1","H6");
        reject(g,"D1","D3"); reject(g,"E1","E2"); reject(g,"E2","E5"); reject(g,"E2","D3");
        move(g,"G1","F3"); move(g,"D7","D5"); move(g,"E2","E4"); move(g,"D5","E4");
        check(g.history().get(3).captured() instanceof Pawn,"Capture history");
        check(g.getPieceAt(pos("E4")).getColor()==Color.BLACK,"Capture board");
        String saved=g.saveText(); GameController loaded=new GameController(); loaded.loadText(saved);
        check(saved.equals(loaded.saveText()),"Save round trip");
        check(loaded.undo(),"Undo capture");
        check(loaded.getPieceAt(pos("E4")).getColor()==Color.WHITE,"Undo restores pawn");
        check(loaded.getPieceAt(pos("D5")).getColor()==Color.BLACK,"Undo restores mover");
        check(loaded.undo(),"Undo prior move after load");
        check(loaded.getPieceAt(pos("E2")) instanceof Pawn,"Undo restores original position");
        try { loaded.loadText(saved.replace("BLACK", "WHITE").replace("HISTORY 4", "HISTORY 5")); throw new AssertionError("Bad save accepted"); }
        catch (IllegalArgumentException expected) { checks++; }
        g.newGame();
        // Check from a bishop and legal blocking response.
        move(g,"E2","E4"); move(g,"E7","E5"); move(g,"D2","D3"); move(g,"F8","B4");
        check(g.isInCheck(Color.WHITE),"Bishop check");
        reject(g,"A2","A3");
        move(g,"C2","C3"); check(!g.isInCheck(Color.WHITE),"Block check");
        g.newGame();
        // A knight on C3 is pinned to the king by the bishop on B4.
        move(g,"D2","D4"); move(g,"E7","E5"); move(g,"B1","C3"); move(g,"F8","B4");
        check(!g.isInCheck(Color.WHITE),"Pinned knight shields king");
        reject(g,"C3","B5");
        g.newGame();
        move(g,"F2","F3"); move(g,"E7","E5"); move(g,"G2","G4"); move(g,"D8","H4");
        check(g.isInCheck(Color.WHITE),"Fool's mate check");
        check(g.isCheckmate(Color.WHITE),"Fool's mate"); check(g.isGameOver(),"Game over");
        check(!g.isCheckmate(Color.BLACK),"Winner not mated"); reject(g,"A2","A3");
        saved=g.saveText(); loaded.loadText(saved); check(loaded.isGameOver(),"Loaded mate");
        check(g.undo(),"Undo mate"); check(!g.isGameOver(),"Undo reopens game");
        g.newGame();
        move(g,"E2","E4"); move(g,"D7","D5"); move(g,"F1","B5"); move(g,"C7","C6");
        reject(g,"B5","B8"); move(g,"B5","C6");
        g.newGame(); move(g,"A2","A4"); move(g,"H7","H5"); move(g,"A1","A3"); move(g,"H8","H6");
        check(g.getPieceAt(pos("A3")) instanceof Rook,"Rook legal move");
        g.newGame(); check(!g.isGameOver() && g.history().isEmpty(),"Reset");
        System.out.println("PASS: " + checks + " assertions");
    }
}
