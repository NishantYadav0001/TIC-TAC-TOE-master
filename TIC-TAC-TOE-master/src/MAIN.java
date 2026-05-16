import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MAIN {

    static String[] box;
    static String turn;
    static Scanner sc = new Scanner(System.in);

    // Check winner or draw
    public static String checkWinner() {

        String[] winPatterns = {
                box[0] + box[1] + box[2],
                box[3] + box[4] + box[5],
                box[6] + box[7] + box[8],
                box[0] + box[3] + box[6],
                box[1] + box[4] + box[7],
                box[2] + box[5] + box[8],
                box[0] + box[4] + box[8],
                box[2] + box[4] + box[6]
        };

        for (String s : winPatterns) {
            if (s.equals("XXX")) return "X";
            if (s.equals("OOO")) return "O";
        }

        // Draw check
        for (String s : box) {
            if (!s.equals("X") && !s.equals("O")) {
                return null;
            }
        }
        return "Draw";
    }

    // Print game board
    public static void printBoard() {
        System.out.println("| --- | --- | --- |");
        System.out.println("|  " + box[0] + "  |  " + box[1] + "  |  " + box[2] + "  |");
        System.out.println("| --- | --- | --- |");
        System.out.println("|  " + box[3] + "  |  " + box[4] + "  |  " + box[5] + "  |");
        System.out.println("| --- | --- | --- |");
        System.out.println("|  " + box[6] + "  |  " + box[7] + "  |  " + box[8] + "  |");
        System.out.println("| --- | --- | --- |");
    }

    // Play game logic
    public static void playGame() {

        box = new String[9];

        for (int i = 0; i < 9; i++) {
            box[i] = String.valueOf(i + 1);
        }

        System.out.println("Choose who wants first move (X or O): ");
        turn = sc.nextLine();

        int attempt = 3;
        while (attempt > 0 && !turn.equalsIgnoreCase("X") && !turn.equalsIgnoreCase("O")) {
            System.out.println("Invalid choice! Attempts left: " + attempt);
            turn = sc.nextLine();
            attempt--;
        }

        if (!turn.equalsIgnoreCase("X") && !turn.equalsIgnoreCase("O")) {
            turn = "X"; // default
        }

        System.out.println("\nWelcome to TIC TAC TOE\n");
        printBoard();

        String winner = null;

        while (winner == null) {

            System.out.println("Player " + turn + ", choose a slot (1-9):");

            try {
                int input = sc.nextInt();

                if (input >= 1 && input <= 9) {

                    if (box[input - 1].equals(String.valueOf(input))) {

                        box[input - 1] = turn;
                        turn = turn.equals("X") ? "O" : "X";
                        printBoard();
                        winner = checkWinner();

                    } else {
                        System.out.println("Slot already taken! Choose another.");
                    }

                } else {
                    System.out.println("Enter a number between 1 and 9!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.nextLine();
            }
        }

        if (winner.equals("Draw")) {
            System.out.println("It's a Draw 🤝");
        } else {
            System.out.println("Winner of this game is: " + winner + " 🎉🎉");
        }
    }

    // Play again decision
    public static void decision() {

        sc.nextLine(); // clear buffer
        System.out.println("Do you want to play again? (Y/N): ");
        String choice = sc.nextLine();

        int attempt = 3;
        while (attempt > 0 && !choice.equalsIgnoreCase("Y") && !choice.equalsIgnoreCase("N")) {
            System.out.println("Invalid input! Attempts left: " + attempt);
            choice = sc.nextLine();
            attempt--;
        }

        if (choice.equalsIgnoreCase("Y")) {
            playGame();
            decision();
        } else {
            System.out.println("Thanks for playing! See you soon 👋");
        }
    }

    public static void main(String[] args) {
        playGame();
        decision();
    }
}
