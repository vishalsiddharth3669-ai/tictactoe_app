import java.util.Scanner;

public class TicTacToeuc5
 {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        char[][] board = {
                {'-', '-', '-'},
                {'-', '-', '-'},
                {'-', '-', '-'}
        };

        int slot = getUserInput();

        if (isValidSlot(board, slot)) {

            int[] pos = convertSlotToIndex(slot);
            int row = pos[0];
            int col = pos[1];

            System.out.println("Valid move at (" + row + ", " + col + ")");
        } else {
            System.out.println("Invalid move! Try again.");
        }
    }

    public static int getUserInput() {
        System.out.print("Enter slot (1-9): ");
        return scanner.nextInt();
    }

    public static int[] convertSlotToIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    public static boolean isValidSlot(char[][] board, int slot) {

        // Check slot range (1–9)
        if (slot < 1 || slot > 9) {
            System.out.println("Invalid slot! Enter between 1 and 9.");
            return false;
        }

        // Convert to row & col
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;

        // Check if empty
        if (board[row][col] != '-') {
            System.out.println("Cell already occupied!");
            return false;
        }

        return true;
    }
}