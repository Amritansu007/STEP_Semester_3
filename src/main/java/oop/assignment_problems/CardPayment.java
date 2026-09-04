package oop.assignment_problems;

public class CardPayment extends Payment {

    public double payWithProcessingFee(double amount) {
        double total = amount * 1.02;
        System.out.println("Charged (card, incl. fee): Rs " + total);
        return total;
    }
}