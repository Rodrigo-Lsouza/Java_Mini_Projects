
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean playAgain = true;
        String[][] game;

        System.out.println("*************");
        System.out.println("  TIC TAC TOE");
        System.out.println("*************");

        while (playAgain) {

            // Reset game
            game = new String[][] {
                    {"_", "_", "_"},
                    {"_", "_", "_"},
                    {"_", "_", "_"}
            };

            int plays = 0;
            boolean gameOver = false;
            String player = "X";

            // Main game loop
            while (!gameOver) {

                System.out.println("\nPlayer " +
                        (player.equals("X") ? "1" : "2"));

                int row;
                int column;

                // Get row
                System.out.print("Type your row (1-3): ");
                row = sc.nextInt() - 1;
                while (row < 0 || row > 2) {
                    System.out.print("Invalid row. Try again: ");
                    row = sc.nextInt() - 1;
                }

                // Get column
                System.out.print("Type your column (1-3): ");
                column = sc.nextInt() - 1;
                while (column < 0 || column > 2) {
                    System.out.print("Invalid column. Try again: ");
                    column = sc.nextInt() - 1;
                }

                // Validate move
                if (!game[row][column].equals("_")) {
                    System.out.println("Position occupied! Try again.");
                    continue;
                }

                // Make move
                game[row][column] = player;
                plays++;

                // Print game
                PrintGame(game);

                // Check winner
                if (WinLose(game, player)) {
                    System.out.println(
                            "Player " + (player.equals("X") ? "1" : "2") + " won!"
                    );
                    gameOver = true;
                }

                // Check draw
                else if (plays >= 9) {
                    System.out.println("It's a Draw!");
                    System.out.println("None of the players win.");
                    gameOver = true;
                }

                // Switch player
                else {
                    player = player.equals("X") ? "O" : "X";
                }
            }

            // Play again
            System.out.print("\nWanna play again (Y/N): ");
            char newGame = sc.next().toUpperCase().charAt(0);
            while (newGame != 'Y' && newGame != 'N') {
                System.out.print("Invalid option. Type Y or N: ");
                newGame = sc.next().toUpperCase().charAt(0);
            }
            playAgain = (newGame == 'Y');
        }
        System.out.println("Thanks for playing!");
        sc.close();
    }

    // Check winner
    static boolean WinLose(String[][] game, String player) {

        // Check rows
        for (int i = 0; i < 3; i++) {
            if (game[i][0].equals(player) && game[i][1].equals(player) && game[i][2].equals(player)) {
                return true;
            }
        }

        // Check columns
        for (int j = 0; j < 3; j++) {
            if (game[0][j].equals(player) && game[1][j].equals(player) && game[2][j].equals(player)) {
                return true;
            }
        }

        // Check diagonals
        if (game[0][0].equals(player) && game[1][1].equals(player) && game[2][2].equals(player)) {
            return true;
        }

        if (game[0][2].equals(player) && game[1][1].equals(player) && game[2][0].equals(player)) {
            return true;
        }
        return false;
    }

    // Print game
    static void PrintGame(String[][] game) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + game[i][j] + " ");
                if (j < 2) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < 2) {
                System.out.println("---+---+---");
            }
        }
    }
}