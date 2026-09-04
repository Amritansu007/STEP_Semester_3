package string.class_problems;

import java.util.Scanner;

public class MaskedPhoneNumberFormatter {

    public static String maskPhoneNumber(String phoneNumber) {

        String digits = phoneNumber.replaceAll("[^0-9]", "");

        if (digits.length() != 10) {
            return "Invalid phone number";
        }

        return "******" + digits.substring(6);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine();

        System.out.println("Masked Number: " + maskPhoneNumber(phoneNumber));

        scanner.close();
    }
}