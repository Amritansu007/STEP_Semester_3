package string.class_problems;

import java.util.Scanner;

public class FileExtensionValidator {

    public static boolean isValidExtension(String fileName) {

        int lastDot = fileName.lastIndexOf('.');

        if (lastDot <= 0 || lastDot == fileName.length() - 1) {
            return false;
        }

        String extension = fileName.substring(lastDot + 1).toLowerCase();

        return extension.equals("jpg")
                || extension.equals("jpeg")
                || extension.equals("png")
                || extension.equals("pdf")
                || extension.equals("txt");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter file name: ");
        String fileName = scanner.nextLine().trim();

        if (isValidExtension(fileName)) {
            System.out.println("Valid file extension.");
        } else {
            System.out.println("Invalid file extension.");
        }

        scanner.close();
    }
}