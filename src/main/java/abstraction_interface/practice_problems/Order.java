package abstraction_interface.practice_problems;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private Customer customer;
    private List<Product> products;
    private String status;

    public Order(Customer customer) {
        this.customer = customer;
        this.products = new ArrayList<>();
        this.status = "Pending";
    }

    public void addProduct(Product product, int quantity) {
        for (int i = 0; i < quantity; i++) {
            products.add(product);
        }
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public double getTotal() {
        double total = 0;

        for (Product product : products) {
            total += product.getPrice();
        }

        return total;
    }

    public boolean pay(PaymentMethod paymentMethod) {

        if (isEmpty()) {
            System.out.println(
                    "Cannot process payment for an empty order."
            );
            return false;
        }

        System.out.println(
                "Payment initiated via "
                        + paymentMethod.getMethodName()
                        + " for Order "
                        + customer.getCustomerId()
        );

        boolean success =
                paymentMethod.processPayment(getTotal());

        if (success) {
            status = "Paid";
            System.out.println(
                    "Payment for Order "
                            + customer.getCustomerId()
                            + " successful."
            );
        } else {
            System.out.println(
                    "Payment for Order "
                            + customer.getCustomerId()
                            + " failed."
            );
        }

        System.out.println(
                "Order status: " + status
        );

        return success;
    }

    public String getStatus() {
        return status;
    }
}
