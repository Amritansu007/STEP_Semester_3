package string.assignment_problems;

import java.util.Scanner;

public class AtmPinLengthValidator {

    public static boolean isValidPin(String pin) {

        return pin.length() == 4 && pin.matches("\\d+");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter ATM PIN: ");
        String pin = scanner.nextLine().trim();

        if (isValidPin(pin)) {
            System.out.println("Valid PIN");
        } else {
            System.out.println("Invalid PIN");
        }

        scanner.close();
    }
}