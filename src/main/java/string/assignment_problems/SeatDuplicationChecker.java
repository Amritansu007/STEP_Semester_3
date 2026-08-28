package string.assignment_problems;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class SeatDuplicationChecker {

    public static boolean hasDuplicateSeats(String[] seatNumbers) {

        Set<String> seats = new HashSet<>();

        for (String seat : seatNumbers) {
            if (!seats.add(seat)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();
        scanner.nextLine();

        String[] seatNumbers = new String[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.print("Enter seat number for Student " + (i + 1) + ": ");
            seatNumbers[i] = scanner.nextLine().trim();
        }

        if (hasDuplicateSeats(seatNumbers)) {
            System.out.println("Duplicate seat number found.");
        } else {
            System.out.println("No duplicate seat numbers found.");
        }

        scanner.close();
    }
}