package Tic_Tac_Toe_Game;
import java.util.*;

public class Game_Tic_Tac_Toe {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Tic Tac Toe!");

        // Create an empty board
        char[][] board = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        // Display the empty board
        printBoard(board);

        // Start the game
        char currentPlayer = 'X';

        for (int turn = 0; turn < 9; turn++) {
            System.out.println("Player " + currentPlayer + "'s turn");

            int row, column;

            // Input validation
            while (true) {
                System.out.print("Enter row (0, 1, or 2): ");
                row = scanner.nextInt();
                System.out.print("Enter column (0, 1, or 2): ");
                column = scanner.nextInt();

                if (row >= 0 && row <= 2 && column >= 0 && column <= 2) {
                    if (board[row][column] == ' ') {
                        break; // valid move
                    } else {
                        System.out.println("Cell already occupied! Try again.");
                    }
                } else {
                    System.out.println("Invalid input! Row and column must be 0, 1, or 2.");
                }
            }

            // Place the current player's symbol
            board[row][column] = currentPlayer;

            // Display updated board
            printBoard(board);

            // Check for winner
            if (checkWinner(board, currentPlayer)) {
                System.out.println("Player " + currentPlayer + " wins!");
                return; // exit the game
            }

            // Switch player
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        // If loop ends without winner → draw
        System.out.println("It's a draw!");
    }

    // Method to print the board
    public static void printBoard(char[][] board) {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) {
                    System.out.print(" | ");
                }
            }
            System.out.println();
            if (i < 2) {
                System.out.println("---------");
            }
        }
        System.out.println();
    }

    // Method to check for a winner
    public static boolean checkWinner(char[][] board, char player) {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }
        }

        // Check columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player &&
                board[1][j] == player &&
                board[2][j] == player) {
                return true;
            }
        }

        // Check diagonals
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
            (board[0][2] == player && board[1][1] == player && board[2][0] == player)) {
            return true;
        }

        return false;
    }
}
