public class Boarduc6 {
    private char[][] board;

    public Board(int size) {
        board = new char[size][size];

        // Initialize board with empty spaces
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = '-';
            }
        }
    }

    // Method to place a move
    public boolean placeMove(int row, int col, char symbol) {
        // Check bounds
        if (row < 0 || row >= board.length || col < 0 || col >= board.length) {
            System.out.println("Invalid position!");
            return false;
        }

        // Check if cell is already occupied
        if (board[row][col] != '-') {
            System.out.println("Cell already occupied!");
            return false;
        }

        // Place symbol (STATE UPDATE)
        board[row][col] = symbol;
        return true;
    }

    // Display board
    public void printBoard() {
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}