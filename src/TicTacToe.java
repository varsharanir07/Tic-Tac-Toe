
import java.util.Random;

public class TicTacToe {

    // UC5: Validate move
    public static boolean validateMove(char[][] board, int row, int col) {
        return (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-');
    }

    // UC6: Place move
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // UC4: Convert slot (1–9) to row & column
    public static int[] getRowColFromSlot(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    // UC7: Computer makes a random move
    public static void computerMove(char[][] board, char symbol) {
        Random rand = new Random();
        boolean movePlaced = false;

        while (!movePlaced) {
            int slot = rand.nextInt(9) + 1; // generates 1–9

            int[] position = getRowColFromSlot(slot);
            int row = position[0];
            int col = position[1];

            if (validateMove(board, row, col)) {
                placeMove(board, row, col, symbol);
                movePlaced = true;
                System.out.println("Computer placed at slot: " + slot);
            }
        }
    }

    // Print board (for testing)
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

        computerMove(board, 'O');

        System.out.println("Board after computer move:");
        printBoard(board);
    }
}