public class TicTacToe {

    public static void main(String[] args) {

        // Step 1: Create 3x3 board
        char[][] board = new char[3][3];

        // Step 2: Initialize board with '-'
        initializeBoard(board);

        // Step 3: Display board
        printBoard(board);
    }

    // Method to initialize board
    public static void initializeBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // Method to print board
    public static void printBoard(char[][] board) {
        System.out.println("Tic-Tac-Toe Board:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println(); // Move to next line
        }
    }
}
