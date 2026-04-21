

import java.util.Scanner;

    public class TicTacToe {

        // Method to convert slot → row & column
        public static int[] convertSlot(int slot) {

            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            return new int[]{row, col};
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter slot number (1-9): ");
            int slot = sc.nextInt();

            int[] position = convertSlot(slot);

            System.out.println("Row: " + position[0]);
            System.out.println("Column: " + position[1]);
        }
    }