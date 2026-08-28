package string.class_problems;
import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    static String playRound(String playerMove, String computerMove) {

        if (playerMove.equalsIgnoreCase(computerMove)) {
            return "Draw";
        }

        if ((playerMove.equalsIgnoreCase("Rock") && computerMove.equalsIgnoreCase("Scissors")) ||
            (playerMove.equalsIgnoreCase("Paper") && computerMove.equalsIgnoreCase("Rock")) ||
            (playerMove.equalsIgnoreCase("Scissors") && computerMove.equalsIgnoreCase("Paper"))) {
            return "Player Wins";
        }

        return "Computer Wins";
    }

    static boolean isValidMove(String move) {
        return move.equalsIgnoreCase("Rock") ||
               move.equalsIgnoreCase("Paper") ||
               move.equalsIgnoreCase("Scissors");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] moves = {"Rock", "Paper", "Scissors"};

        int N = 5;
        int wins = 0;
        int losses = 0;
        int draws = 0;

        String[] playerMoves = new String[N];
        String[] computerMoves = new String[N];
        String[] results = new String[N];

        for (int i = 0; i < N; i++) {

            String playerMove;

            while (true) {
                System.out.println("\nRound " + (i + 1));
                System.out.print("Enter your move (Rock/Paper/Scissors): ");
                playerMove = sc.nextLine().trim();

                if (isValidMove(playerMove)) {
                    break;
                }

                System.out.println("Invalid choice! Please enter Rock, Paper, or Scissors.");
            }

            String computerMove = moves[random.nextInt(3)];

            String result = playRound(playerMove, computerMove);

            playerMoves[i] = playerMove;
            computerMoves[i] = computerMove;
            results[i] = result;

            if (result.equals("Player Wins")) {
                wins++;
            } else if (result.equals("Computer Wins")) {
                losses++;
            } else {
                draws++;
            }

            System.out.println("Computer Move: " + computerMove);
            System.out.println("Result: " + result);
        }

        double winPercentage = ((double) wins / N) * 100;

        System.out.println("\n==============================================");
        System.out.println("              FINAL SUMMARY");
        System.out.println("==============================================");

        System.out.printf("%-8s %-15s %-15s %-15s%n",
                "Round", "Player Move", "Computer Move", "Result");

        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < N; i++) {
            System.out.printf("%-8d %-15s %-15s %-15s%n",
                    (i + 1), playerMoves[i], computerMoves[i], results[i]);
        }

        System.out.println("--------------------------------------------------------------");
        System.out.println("Wins   : " + wins);
        System.out.println("Losses : " + losses);
        System.out.println("Draws  : " + draws);
        System.out.printf("Win %%  : %.1f%%%n", winPercentage);

        sc.close();
    }
}