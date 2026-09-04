package string.assignment_problems;

import java.util.Scanner;

public class LibraryIsbnNormalizer {

    public static String normalizeISBN(String isbn) {

        return isbn.replaceAll("[^0-9Xx]", "").toUpperCase();
    }

    public static boolean isValidISBN(String isbn) {

        String normalized = normalizeISBN(isbn);

        if (normalized.length() == 10) {
            return isValidISBN10(normalized);
        }

        if (normalized.length() == 13) {
            return isValidISBN13(normalized);
        }

        return false;
    }

    public static boolean isValidISBN10(String isbn) {

        for (int i = 0; i < 9; i++) {
            if (!Character.isDigit(isbn.charAt(i))) {
                return false;
            }
        }

        if (!(Character.isDigit(isbn.charAt(9)) || isbn.charAt(9) == 'X')) {
            return false;
        }

        int sum = 0;

        for (int i = 0; i < 10; i++) {
            int value = isbn.charAt(i) == 'X' ? 10 : isbn.charAt(i) - '0';
            sum += value * (10 - i);
        }

        return sum % 11 == 0;
    }

    public static boolean isValidISBN13(String isbn) {

        if (!isbn.matches("\\d{13}")) {
            return false;
        }

        int sum = 0;

        for (int i = 0; i < 13; i++) {
            int digit = isbn.charAt(i) - '0';

            if (i % 2 == 0) {
                sum += digit;
            } else {
                sum += digit * 3;
            }
        }

        return sum % 10 == 0;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();

        String normalized = normalizeISBN(isbn);

        System.out.println("Normalized ISBN: " + normalized);

        if (isValidISBN(normalized)) {
            System.out.println("Valid ISBN");
        } else {
            System.out.println("Invalid ISBN");
        }

        scanner.close();
    }
}