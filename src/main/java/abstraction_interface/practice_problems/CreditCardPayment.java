package abstraction_interface.practice_problems;

public class CreditCardPayment implements PaymentMethod {

    @Override
    public boolean processPayment(double amount) {
        return true;
    }

    @Override
    public String getMethodName() {
        return "Credit Card";
    }
}