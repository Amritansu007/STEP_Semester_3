package string.assignment_problems;

import java.util.Scanner;

public class ProductInventoryCsvParser {

    public static void parseProduct(String csvLine) {

        String[] fields = csvLine.split(",");

        if (fields.length != 3) {
            System.out.println("Invalid Product Record");
            return;
        }

        String productName = fields[0].trim();
        String productId = fields[1].trim();
        String quantity = fields[2].trim();

        if (productName.isEmpty() || productId.isEmpty() || !quantity.matches("\\d+")) {
            System.out.println("Invalid Product Record");
            return;
        }

        System.out.println("Product: " + productName
                + " | ID: " + productId
                + " | Quantity: " + quantity);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter product record: ");
        String csvLine = scanner.nextLine();

        parseProduct(csvLine);

        scanner.close();
    }
}