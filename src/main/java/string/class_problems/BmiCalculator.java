package string.class_problems;

import java.util.Scanner;

public class BmiCalculator {

    public static String getBmiStatus(double bmi) {

        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static void printWellnessReport(double[] heights, double[] weights) {

        System.out.println("\n================ WELLNESS REPORT ================");
        System.out.printf("%-10s %-12s %-12s %-10s %-15s%n",
                "Person", "Height (m)", "Weight (kg)", "BMI", "Status");

        System.out.println("---------------------------------------------------------------");

        for (int i = 0; i < heights.length; i++) {

            double bmi = weights[i] / (heights[i] * heights[i]);
            String status = getBmiStatus(bmi);

            System.out.printf("%-10d %-12.2f %-12.2f %-10.2f %-15s%n",
                    i + 1,
                    heights[i],
                    weights[i],
                    bmi,
                    status);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int numberOfPeople = 10;

        double[] heights = new double[numberOfPeople];
        double[] weights = new double[numberOfPeople];

        System.out.println("=== BMI Calculator for a Team ===");

        for (int i = 0; i < numberOfPeople; i++) {

            System.out.print("\nEnter height of Person " + (i + 1) + " in meters: ");
            heights[i] = scanner.nextDouble();

            while (heights[i] <= 0) {
                System.out.print("Height must be greater than 0. Enter again: ");
                heights[i] = scanner.nextDouble();
            }

            System.out.print("Enter weight of Person " + (i + 1) + " in kg: ");
            weights[i] = scanner.nextDouble();

            while (weights[i] <= 0) {
                System.out.print("Weight must be greater than 0. Enter again: ");
                weights[i] = scanner.nextDouble();
            }
        }

        printWellnessReport(heights, weights);

        scanner.close();
    }
}