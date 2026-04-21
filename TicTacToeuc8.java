import java.util.Random;

public class TicTacToeuc8{

    static char[] board = new char[10]; // index 1–9 used
    static char COMPUTER = 'O';

    public static void computerMove() {
        Random rand = new Random();
        int move;

        // Loop until valid move is found
        while (true) {
            move = rand.nextInt(9) + 1; // generates 1–9

            if (isValidMove(move)) {
                makeMove(move, COMPUTER);
                System.out.println("Computer placed at position: " + move);
                break;
            }
        }
    }

    public static boolean isValidMove(int position) {
        return board[position] != 'X' && board[position] != 'O';
    }

    public static void makeMove(int position, char player) {
        board[position] = player;
    }
}