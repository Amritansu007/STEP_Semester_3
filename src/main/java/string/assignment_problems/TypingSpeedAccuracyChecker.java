package string.assignment_problems;

import java.util.Scanner;

public class TypingSpeedAccuracyChecker {

    public static int countCorrectCharacters(String originalText, String typedText) {

        int correctCharacters = 0;
        int length = Math.min(originalText.length(), typedText.length());

        for (int i = 0; i < length; i++) {
            if (originalText.charAt(i) == typedText.charAt(i)) {
                correctCharacters++;
            }
        }

        return correctCharacters;
    }

    public static double calculateAccuracy(String originalText, String typedText) {

        if (originalText.length() == 0) {
            return 0.0;
        }

        int correctCharacters = countCorrectCharacters(originalText, typedText);

        return (correctCharacters * 100.0) / originalText.length();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the original text: ");
        String originalText = scanner.nextLine();

        System.out.print("Enter the typed text: ");
        String typedText = scanner.nextLine();

        int correctCharacters = countCorrectCharacters(originalText, typedText);
        int totalCharacters = originalText.length();

        double accuracy = calculateAccuracy(originalText, typedText);

        System.out.println("\n========== Typing Accuracy Report ==========");
        System.out.println("Original Text    : " + originalText);
        System.out.println("Typed Text       : " + typedText);
        System.out.println("Correct Characters: " + correctCharacters);
        System.out.println("Total Characters : " + totalCharacters);
        System.out.printf("Accuracy         : %.2f%%%n", accuracy);

        scanner.close();
    }
}