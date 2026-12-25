# Employee Record Management System — Combined Project

This folder combines the four supplied phases into one project with a single launcher.
Each phase remains a separate Java application so that its original features and class
names do not conflict with the other phases.

## Requirements
- JDK 8 or newer (JDK 17/21 recommended)
- Windows: `javac` and `java` available in PATH

## Run on Windows
1. Extract the ZIP file completely.
2. Open the extracted `Employee_Record_Management_Combined` folder.
3. Double-click `run.bat`.
4. The script compiles all four phases and opens the main menu.
5. Select Phase 1, 2, 3, or 4.

You can also open a terminal in this folder and run:
```bat
run.bat
```

## Project structure
- `Launcher.java` — main menu for all phases
- `phase1/` — Phase 1 source
- `phase2/` — Phase 2 source
- `phase3/` — Phase 3 source
- `phase4/` — Phase 4 source
- `run.bat` — compiles the phases and launches the menu
- `build/` — generated automatically when you run the project

## Notes
- The original phase source files are preserved.
- The launcher starts the selected phase as a separate Java process.
- Employee data is not automatically shared between the four phase applications;
  each phase retains its own original implementation and data handling.
