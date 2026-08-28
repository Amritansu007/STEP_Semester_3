package string.assignment_problems;

import java.util.Scanner;

public class WarehouseInventoryBalancer {

    public static int calculateTotalInventory(int[] inventory) {

        int total = 0;

        for (int quantity : inventory) {
            total += quantity;
        }

        return total;
    }

    public static double calculateAverageInventory(int[] inventory) {

        if (inventory.length == 0) {
            return 0.0;
        }

        return (double) calculateTotalInventory(inventory) / inventory.length;
    }

    public static int findMaximumInventory(int[] inventory) {

        int maximum = inventory[0];

        for (int quantity : inventory) {
            if (quantity > maximum) {
                maximum = quantity;
            }
        }

        return maximum;
    }

    public static int findMinimumInventory(int[] inventory) {

        int minimum = inventory[0];

        for (int quantity : inventory) {
            if (quantity < minimum) {
                minimum = quantity;
            }
        }

        return minimum;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of warehouses: ");
        int numberOfWarehouses = scanner.nextInt();

        if (numberOfWarehouses <= 0) {
            System.out.println("Invalid number of warehouses.");
            scanner.close();
            return;
        }

        int[] inventory = new int[numberOfWarehouses];

        for (int i = 0; i < numberOfWarehouses; i++) {

            System.out.print("Enter inventory for Warehouse " + (i + 1) + ": ");
            inventory[i] = scanner.nextInt();

            while (inventory[i] < 0) {
                System.out.print("Inventory cannot be negative. Enter again: ");
                inventory[i] = scanner.nextInt();
            }
        }

        int total = calculateTotalInventory(inventory);
        double average = calculateAverageInventory(inventory);
        int maximum = findMaximumInventory(inventory);
        int minimum = findMinimumInventory(inventory);

        System.out.println("\n========== Warehouse Inventory Report ==========");
        System.out.println("Total Inventory   : " + total);
        System.out.printf("Average Inventory : %.2f%n", average);
        System.out.println("Maximum Inventory : " + maximum);
        System.out.println("Minimum Inventory : " + minimum);

        scanner.close();
    }
}