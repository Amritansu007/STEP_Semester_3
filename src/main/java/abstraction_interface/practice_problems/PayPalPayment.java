package abstraction_interface.practice_problems;

public class PayPalPayment implements PaymentMethod {

    @Override
    public boolean processPayment(double amount) {
        return false;
    }

    @Override
    public String getMethodName() {
        return "PayPal";
    }
}