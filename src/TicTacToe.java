import java.util.Random;

public class TicTacToe {

    static char userSymbol;
    static char computerSymbol;
    static boolean isUserTurn;

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        initializeBoard(board);
        printBoard(board);

        toss();   // UC2 logic
    }

    // UC2: Toss Method
    public static void toss() {
        Random rand = new Random();

        // 0 → User, 1 → Computer
        int tossResult = rand.nextInt(2);

        if (tossResult == 0) {
            isUserTurn = true;
            userSymbol = 'X';
            computerSymbol = 'O';

            System.out.println("User won the toss!");
            System.out.println("User plays first with symbol X");
        } else {
            isUserTurn = false;
            userSymbol = 'O';
            computerSymbol = 'X';

            System.out.println("Computer won the toss!");
            System.out.println("Computer plays first with symbol X");
        }
    }

    // UC1 methods (keep these)
    public static void initializeBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    public static void printBoard(char[][] board) {
        System.out.println("Tic-Tac-Toe Board:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}