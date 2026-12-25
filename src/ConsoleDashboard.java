package src;

import java.util.Scanner;

public class ConsoleDashboard {

    private Scanner sc;

    ConsoleDashboard(Scanner sc) {
        this.sc = sc;
    }

    public Board giveBoard() {

        int user = 0;

        while (true) {

            System.out.println("Choose your difficulty level");
            System.out.println("1.Easy\n2.Medium\n3.Hard");
            user = sc.nextInt();
            sc.nextLine();
            if (user == 1) {
                Board b1 = new Board(8, 8, 10);
                return b1;
            }
            if (user == 2) {
                Board b1 = new Board(12, 12, 20);
                return b1;
            }
            if (user == 3) {
                Board b1 = new Board(16, 16, 40);
                return b1;
            } else {
                System.out.println("Enter number 1/2/3.");
                continue;

            }
        }

    }

    public void showInstructions() {
        System.out.println("=== MINESWEEPER INSTRUCTIONS ===");
        System.out.println("Difficulty Modes:");
        System.out.println("  1. Easy   : 8x8 Grid, 10 Mines   (Rows: A-H, Cols: 1-8)");
        System.out.println("  2. Medium : 12x12 Grid, 20 Mines (Rows: A-L, Cols: 1-12)");
        System.out.println("  3. Hard   : 16x16 Grid, 40 Mines (Rows: A-P, Cols: 1-16)");
        System.out.println();
        System.out.println("How to Play:");
        System.out.println("  - Enter move as <Row><Col><Action> (e.g., A1U, B10F)");
        System.out.println("  - U : Uncover a cell");
        System.out.println("  - F : Flag or Unflag a suspected mine");
        System.out.println("  - Reveal all safe cells to win. Avoid hitting a mine!");
        System.out.println("================================\n\n");
    }
}
