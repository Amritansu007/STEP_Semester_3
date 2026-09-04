package string.assignment_problems;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class StopWordFilteredWordFrequency {

    public static void generateReport(String text, String stopWords) {

        Set<String> stopWordSet = new HashSet<>();

        String[] stopWordsArray = stopWords.toLowerCase().split("\\s+");

        for (String word : stopWordsArray) {
            stopWordSet.add(word);
        }

        String[] words = text.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", "")
                .split("\\s+");

        Map<String, Integer> frequency = new HashMap<>();

        for (String word : words) {

            if (word.isEmpty() || stopWordSet.contains(word)) {
                continue;
            }

            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word Frequency Report:");

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        System.out.print("Enter stop words separated by spaces: ");
        String stopWords = scanner.nextLine();

        generateReport(text, stopWords);

        scanner.close();
    }
}