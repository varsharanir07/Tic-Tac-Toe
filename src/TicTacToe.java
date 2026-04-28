
public class TicTacToe {

    // UC6: Method to place a move on the board
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Utility method to print the board (for testing)
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Example usage
    public static void main(String[] args) {

        char[][] board = {
                {'-', '-', '-'},
                {'-', '-', '-'},
                {'-', '-', '-'}
        };

        int row = 1;
        int col = 2;
        char symbol = 'X';

        // Assume move is already validated (UC5)
        placeMove(board, row, col, symbol);

        System.out.println("Board after move:");
        printBoard(board);
    }
}