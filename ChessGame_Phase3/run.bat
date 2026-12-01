
@echo off
setlocal
cd /d "%~dp0.."

if not exist "ChessGame_Phase3\out" mkdir "ChessGame_Phase3\out"

echo Compiling Phase 3 Chess Game...

javac -encoding UTF-8 -d "ChessGame_Phase3\out" -sourcepath "ChessGame_Phase1\src;ChessGame_Phase3\src" "ChessGame_Phase3\src\chess\phase3\ChessWindow.java" "ChessGame_Phase3\src\chess\phase3\ChessModel.java" "ChessGame_Phase3\src\chess\phase3\GameController.java"

if errorlevel 1 (
    echo Compilation failed.
    pause
    exit /b 1
)

echo Compilation successful.
echo Starting Chess Game Phase 3...

java -cp "ChessGame_Phase3\out" chess.phase3.ChessWindow

pause
