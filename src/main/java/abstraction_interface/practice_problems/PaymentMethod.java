package abstraction_interface.practice_problems;

public interface PaymentMethod {
    boolean processPayment(double amount);
    String getMethodName();
}