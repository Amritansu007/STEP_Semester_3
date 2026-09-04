package string.class_problems;

import java.util.Scanner;

public class BankTransactionReferenceGenerator {

    public static String generateReference(String accountNumber, String transactionType) {

        if (accountNumber.length() != 10 || !accountNumber.matches("\\d+")) {
            return "Invalid account number";
        }

        if (!transactionType.equalsIgnoreCase("CREDIT")
                && !transactionType.equalsIgnoreCase("DEBIT")) {
            return "Invalid transaction type";
        }

        String lastFourDigits = accountNumber.substring(6);
        String typeCode = transactionType.equalsIgnoreCase("CREDIT") ? "CR" : "DR";

        return "TXN-" + typeCode + "-" + lastFourDigits;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine().trim();

        System.out.print("Enter transaction type: ");
        String transactionType = scanner.nextLine().trim();

        System.out.println("Reference: "
                + generateReference(accountNumber, transactionType));

        scanner.close();
    }
}