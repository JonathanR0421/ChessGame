
# Phase 3 AI Usage Log

## AI Tool Used
ChatGPT

## Purpose
AI was used as a development assistant to help plan,
implement, troubleshoot, and test the Phase 3 graphical
user interface and prepare for backend integration.

## Entry 1: GitHub and Project Setup

Prompt:
How should I organize Phase 3 and work independently
from my teammate using GitHub branches?

AI Suggestions:
- Create a separate feature branch.
- Create an independent Phase 3 project directory.
- Preserve the existing Phase 1 and Phase 2 code.
- Commit changes incrementally.

Implementation:
I cloned the correct repository, created my feature
branch, and organized the Phase 3 project files.

## Entry 2: GUI Preparation

Prompt:
How can I prepare the Phase 2 GUI for Phase 3
without my teammate's completed backend?

AI Suggestions:
- Reuse the existing graphical interface.
- Create a separate Phase 3 package.
- Temporarily retain the Phase 2 chess model.
- Create a batch file to compile and run the game.

Implementation:
I prepared a separate Phase 3 GUI and build script
while preserving the previous project phases.

## Entry 3: Compilation Troubleshooting

Prompt:
Why is my Java chess application failing to compile
or run correctly?

AI Suggestions:
- Check the installed Java compiler and runtime.
- Correct Java environment configuration.
- Replace wildcard filenames with explicit filenames.
- Keep the compiler command on a single line.
- Remove old compiled files before recompiling.

Implementation:
I corrected the Java configuration and batch file.
I successfully compiled and launched the application.

## Entry 4: Controller Architecture

Prompt:
How can I connect the graphical interface to my
teammate's future chess backend?

AI Suggestions:
- Create a GameController class.
- Route GUI operations through the controller.
- Temporarily delegate operations to ChessModel.
- Use consistent method signatures for integration.

Implementation:
I created GameController.java and connected the
graphical interface to it. This prepares the GUI
for integration with the completed backend.

## Entry 5: Check Status and King Highlighting

Prompt:
How can the GUI notify players when their king
is in check?

AI Suggestions:
- Create a method for updating game status.
- Query the controller for check conditions.
- Highlight a threatened king's square in red.
- Temporarily simulate check to test the GUI.

Implementation:
I added the check status warning and king
highlighting. I tested the visual behavior using
a simulated check condition and restored the
temporary controller afterward.

## Entry 6: Reducing GUI Dependencies

Prompt:
How can I remove direct dependencies between
ChessWindow and ChessModel?

AI Suggestions:
- Move formatting access into GameController.
- Create a controller-owned move record.
- Access move history through the controller.

Implementation:
I followed the suggested approach to separate
the graphical interface from the temporary model.

## Entry 7: Checkmate Notification

Prompt:
How should the graphical interface respond when
a player is checkmated?

AI Suggestions:
- Display a winner notification.
- Prevent additional moves after game over.
- Keep the application open after checkmate.
- Allow players to start a new game.
- Remove the previous king-capture notification.

Implementation:
I prepared the GUI to display checkmate results
provided by the backend.

## Limitations and Verification

The current controller temporarily uses the Phase 2
chess model. Actual chess rule enforcement, check
detection, and checkmate detection require integration
with the completed backend.

Simulated check and checkmate conditions are used
only for testing graphical interface behavior.

Final integration and testing are still pending.

## Reflection

AI helped me understand object-oriented design,
separation of responsibilities, Java Swing,
debugging, and GitHub development workflows.

I used AI-generated suggestions as development
guidance and worked through the implementation
incrementally.
