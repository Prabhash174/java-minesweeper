# Minesweeper (Java Console & Swing GUI)

A dual-interface Minesweeper game built in Java, featuring both a **Console (CLI)** version and a **Java Swing GUI** version powered by a shared backend game engine.

## Features
- **Clean Separation of Concerns (MVC-inspired):** Core game logic (`Cell`, `Board`) is completely decoupled from the UI layers (`Main`/`ConsoleDashboard` and `MineSweepGui`).
- **Multiple Difficulty Modes:**
  - **Easy:** 8×8 grid, 10 mines
  - **Medium:** 12×12 grid, 20 mines
  - **Hard:** 16×16 grid, 40 mines
- **Recursive Flood-Fill:** Uncovering an empty cell automatically reveals adjacent empty cells and boundary numbers.
- **Full Flagging Support:** Left-click (or `U` in console) to uncover, Right-click (or `F` in console) to toggle flags.
- **Dynamic Input Validation:** Console mode supports multi-digit column coordinates (e.g., `A1U`, `B10F`, `P16U`).

## Screenshot
![Minesweeper GUI](screenshot/gui.png)

## Project Structure
```text
minesweeper/
├── src/
│   ├── Board.java             # Game logic, mine placement, flood-fill, win/loss checks
│   ├── Cell.java              # Data model for an individual grid cell
│   ├── ConsoleDashboard.java  # Console difficulty selection & instructions
│   ├── Main.java              # Console (CLI) entry point
│   └── MineSweepGui.java      # Java Swing GUI entry point
├── screenshot/
├── .gitignore
└── README.md
```

## How to Run

### Prerequisites
- Java Development Kit (JDK 8 or higher)

### 1. Compile the project
Open a terminal inside the `minesweeper/` root folder and run:
```bash
javac src/*.java
```

### 2. Run the GUI version
```bash
java src.MineSweepGui
```

### 3. Run the Console version
```bash
java src.Main
```

## Controls
- **GUI:** Left-click to uncover a cell | Right-click to flag/unflag | Use top menu/buttons for New Game & Instructions.
- **Console:** Enter `<Row><Col><Action>` (e.g., `A1U` to uncover, `C12F` to flag).
