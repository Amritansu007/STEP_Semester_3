package string.class_problems;
import java.util.Scanner;
public class ReverseCustomerName {
    public static String reverseCustomerName(String customerName) {

        char[] characters = customerName.toCharArray();

        int start = 0;
        int end = characters.length - 1;

        while (start < end) {
            char temporary = characters[start];
            characters[start] = characters[end];
            characters[end] = temporary;

            start++;
            end--;
        }

        return new String(characters);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine();

        String reversedName = reverseCustomerName(customerName);

        System.out.println("\nOriginal Name: " + customerName);
        System.out.println("Reversed Name: " + reversedName);

        scanner.close();
    }
}
