package string.assignment_problems;

import java.util.Scanner;

public class TrafficSignalStreakAnalyzer {

    public static int findLongestStreak(String signals) {

        if (signals.length() == 0) {
            return 0;
        }

        int longestStreak = 1;
        int currentStreak = 1;

        for (int i = 1; i < signals.length(); i++) {

            if (signals.charAt(i) == signals.charAt(i - 1)) {
                currentStreak++;
            } else {
                currentStreak = 1;
            }

            if (currentStreak > longestStreak) {
                longestStreak = currentStreak;
            }
        }

        return longestStreak;
    }

    public static char findStreakSignal(String signals) {

        if (signals.length() == 0) {
            return '\0';
        }

        int longestStreak = 1;
        int currentStreak = 1;
        char longestSignal = signals.charAt(0);

        for (int i = 1; i < signals.length(); i++) {

            if (signals.charAt(i) == signals.charAt(i - 1)) {
                currentStreak++;
            } else {
                currentStreak = 1;
            }

            if (currentStreak > longestStreak) {
                longestStreak = currentStreak;
                longestSignal = signals.charAt(i);
            }
        }

        return longestSignal;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter traffic signal sequence: ");
        String signals = scanner.nextLine().trim().toUpperCase();

        if (signals.length() == 0) {
            System.out.println("Invalid input. Signal sequence cannot be empty.");
        } else {
            int longestStreak = findLongestStreak(signals);
            char signal = findStreakSignal(signals);

            System.out.println("\n========== Traffic Signal Report ==========");
            System.out.println("Signal Sequence : " + signals);
            System.out.println("Longest Streak  : " + longestStreak);
            System.out.println("Signal          : " + signal);
        }

        scanner.close();
    }
}