package abstraction_interface.practice_problems;

public class PaymentProcessingShoppingSystem {

    public static void main(String[] args) {

        Customer customerX =
                new Customer("X", "Customer X");

        Product productA =
                new Product("Product A", 100);

        Product productB =
                new Product("Product B", 50);

        Order orderX =
                new Order(customerX);

        System.out.println(
                "Order created for Customer X."
        );

        orderX.addProduct(productA, 2);
        orderX.addProduct(productB, 1);

        orderX.pay(
                new CreditCardPayment()
        );

        Customer customerY =
                new Customer("Y", "Customer Y");

        Order orderY =
                new Order(customerY);

        orderY.pay(
                new CreditCardPayment()
        );

        Customer customerZ =
                new Customer("Z", "Customer Z");

        Product productC =
                new Product("Product C", 200);

        Order orderZ =
                new Order(customerZ);

        System.out.println(
                "Order created for Customer Z."
        );

        orderZ.addProduct(productC, 1);

        orderZ.pay(
                new PayPalPayment()
        );
    }
}
