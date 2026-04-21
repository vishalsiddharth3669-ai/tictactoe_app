import java.util.Random;

public class TicTacToeuc2 {

    static char humanSymbol;
    static char computerSymbol;
    static char currentPlayer;

    public static void main(String[] args) {

        // Perform toss
        tossToDecidePlayer();

        // Display result
        System.out.println("Human plays: " + humanSymbol);
        System.out.println("Computer plays: " + computerSymbol);
        System.out.println("First turn: " + currentPlayer);
    }

    public static void tossToDecidePlayer() {
        Random random = new Random();

        // 0 → Human starts, 1 → Computer starts
        int toss = random.nextInt(2);

        if (toss == 0) {
            currentPlayer = 'H';   // Human
            humanSymbol = 'X';
            computerSymbol = 'O';
            System.out.println("Human won the toss!");
        } else {
            currentPlayer = 'C';   // Computer
            computerSymbol = 'X';
            humanSymbol = 'O';
            System.out.println("Computer won the toss!");
        }
    }
}