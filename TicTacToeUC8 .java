import java.util.Scanner;

public class TicTacToeUC8 {

    static char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
    };

    static boolean gameOver = false;
    static boolean isPlayer1Turn = true;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (!gameOver) {

            printBoard();

            if (isPlayer1Turn) {
                System.out.println("Player 1 (X) turn:");
                makeMove('X');
            } else {
                System.out.println("Player 2 (O) turn:");
                makeMove('O');
            }

            // Check win condition
            if (checkWin()) {
                printBoard();
                System.out.println((isPlayer1Turn ? "Player 1 (X)" : "Player 2 (O)") + " wins!");
                gameOver = true;
            }
            // Check draw condition
            else if (checkDraw()) {
                printBoard();
                System.out.println("Game is a draw!");
                gameOver = true;
            }
            // Switch turn
            else {
                isPlayer1Turn = !isPlayer1Turn;
            }
        }
    }

    static void makeMove(char symbol) {
        int row, col;

        while (true) {
            System.out.print("Enter row (0-2): ");
            row = scanner.nextInt();
            System.out.print("Enter col (0-2): ");
            col = scanner.nextInt();

            if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ') {
                board[row][col] = symbol;
                break;
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
    }

    static boolean checkWin() {
        // Rows, columns, diagonals
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != ' ' &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {
                return true;
            }

            if (board[0][i] != ' ' &&
                board[0][i] == board[1][i] &&
                board[1][i] == board[2][i]) {
                return true;
            }
        }

        if (board[0][0] != ' ' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) {
            return true;
        }

        if (board[0][2] != ' ' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) {
            return true;
        }

        return false;
    }

    static boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    static void printBoard() {
        System.out.println("\nBoard:");
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) System.out.println("--+---+--");
        }
        System.out.println();
    }
}