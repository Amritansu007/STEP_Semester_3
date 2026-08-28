package string.assignment_problems;

import java.util.Scanner;

public class MovieReviewWordLengthProfiler {

    public static int[] calculateWordLengths(String review) {

        String trimmedReview = review.trim();

        if (trimmedReview.isEmpty()) {
            return new int[0];
        }

        String[] words = trimmedReview.split("\\s+");
        int[] wordLengths = new int[words.length];

        for (int i = 0; i < words.length; i++) {
            wordLengths[i] = words[i].length();
        }

        return wordLengths;
    }

    public static double calculateAverageWordLength(int[] wordLengths) {

        if (wordLengths.length == 0) {
            return 0.0;
        }

        int totalLength = 0;

        for (int length : wordLengths) {
            totalLength += length;
        }

        return (double) totalLength / wordLengths.length;
    }

    public static int findLongestWordLength(int[] wordLengths) {

        if (wordLengths.length == 0) {
            return 0;
        }

        int longest = wordLengths[0];

        for (int length : wordLengths) {
            if (length > longest) {
                longest = length;
            }
        }

        return longest;
    }

    public static int findShortestWordLength(int[] wordLengths) {

        if (wordLengths.length == 0) {
            return 0;
        }

        int shortest = wordLengths[0];

        for (int length : wordLengths) {
            if (length < shortest) {
                shortest = length;
            }
        }

        return shortest;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the movie review: ");
        String review = scanner.nextLine();

        int[] wordLengths = calculateWordLengths(review);

        if (wordLengths.length == 0) {
            System.out.println("No words found in the review.");
            scanner.close();
            return;
        }

        double averageLength = calculateAverageWordLength(wordLengths);
        int longestLength = findLongestWordLength(wordLengths);
        int shortestLength = findShortestWordLength(wordLengths);

        System.out.println("\n========== Movie Review Word Length Report ==========");
        System.out.println("Review: " + review);
        System.out.println("Number of Words      : " + wordLengths.length);
        System.out.printf("Average Word Length  : %.2f%n", averageLength);
        System.out.println("Longest Word Length  : " + longestLength);
        System.out.println("Shortest Word Length : " + shortestLength);

        scanner.close();
    }
}