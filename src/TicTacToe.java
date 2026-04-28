

public class TicTacToe {

    // Method to validate the user's move
    public static boolean validateMove(char[][] board, int row, int col) {

        // Check if row and column are within bounds (0–2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid move! Row and column must be between 0 and 2.");
            return false;
        }

        // Check if the selected cell is empty
        if (board[row][col] != '-') {
            System.out.println("Invalid move! Cell is already occupied.");
            return false;
        }

        // If all checks pass
        return true;
    }

    // Example usage
    public static void main(String[] args) {

        char[][] board = {
                {'-', '-', '-'},
                {'-', '-', '-'},
                {'-', '-', '-'}
        };

        int row = 1;
        int col = 1;

        if (validateMove(board, row, col)) {
            System.out.println("Move accepted!");
            board[row][col] = 'X';
        } else {
            System.out.println("Move rejected!");
        }
    }
}