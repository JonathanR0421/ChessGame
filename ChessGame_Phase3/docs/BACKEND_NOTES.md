# Phase 3 backend integration

## Architecture
- `ChessWindow` uses the existing `GameController` API unchanged.
- `GameController` delegates to `ChessModel`, which owns turn and move history.
- `ChessModel` uses `RulesBoard`, a subclass of the Phase 1 `Board`.
- `RulesBoard` reuses each original `Piece.possibleMoves(Board)` implementation. It simulates moves and restores state to reject moves that expose the king. Checkmate means check plus no legal move.
- Phase 1 Board's two storage fields were changed from private to protected so the Phase 3 subclass can reuse the original board. Phase 1 and Phase 2 behavior otherwise remains unchanged.

## Rules and limitations
Normal movement, captures, turn enforcement, check, king safety and checkmate are implemented. Kings cannot be captured. Stalemate also ends the game (the existing GUI displays generic Game over). Castling, en passant, pawn promotion and other draws are not implemented. Save files use a Phase 3 header; older Phase 2 saves are deliberately rejected because their moves may be illegal. Undo, history, reset and save/load remain supported.

## Build and tests (PowerShell from repository root)
```powershell
javac -encoding UTF-8 -d ChessGame_Phase3/out -sourcepath 'ChessGame_Phase1/src;ChessGame_Phase3/src' ChessGame_Phase3/src/chess/phase3/ChessWindow.java ChessGame_Phase3/tests/BackendTest.java
java -cp ChessGame_Phase3/out BackendTest
```
Run the GUI with `ChessGame_Phase3/run.bat`. Test Fool's Mate: F2 F3, E7 E5, G2 G4, D8 H4. Black should win by checkmate.

## AI assistance (ishark8)
The uploaded Phase 3 branch and the instructor requirements were provided to ChatGPT, asking for a backend compatible with the teammate's controller. ChatGPT generated the RulesBoard implementation, model/controller changes, regression tests and these notes. The implementation reuses the existing Phase 1 movement methods rather than duplicating movement rules. The initial automated test suite was refined to remove an incorrect assumed illegal king move and add a pinned-knight case. Java 21 compilation and the standalone backend tests were executed in the assistant environment. Local GUI verification and Git review remain to be performed by the team. This entry describes actual AI assistance, not a claim of independent manual implementation.
