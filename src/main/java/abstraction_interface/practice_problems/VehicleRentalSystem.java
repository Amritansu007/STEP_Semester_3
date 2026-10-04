package abstraction_interface.practice_problems;

public class VehicleRentalSystem {

    public static void rentVehicle(
            Customer customer,
            Vehicle vehicle,
            int days) {

        if (!vehicle.isAvailable()) {
            System.out.println(
                    vehicle.getVehicleType() + " "
                            + vehicle.getVehicleId()
                            + " is currently unavailable."
            );
            return;
        }

        vehicle.setAvailable(false);

        Rental rental = new Rental(vehicle, customer, days);

        System.out.println(
                vehicle.getVehicleType() + " "
                        + vehicle.getVehicleId()
                        + " rented successfully by "
                        + customer.getName() + "."
        );

        System.out.printf(
                "Rental charge: $%.2f%n",
                rental.calculateTotal()
        );
    }

    public static void returnVehicle(
            Customer customer,
            Vehicle vehicle) {

        if (vehicle.isAvailable()) {
            System.out.println(
                    vehicle.getVehicleType() + " "
                            + vehicle.getVehicleId()
                            + " is already available."
            );
            return;
        }

        vehicle.setAvailable(true);

        System.out.println(
                vehicle.getVehicleType() + " "
                        + vehicle.getVehicleId()
                        + " returned by "
                        + customer.getName() + "."
        );
    }

    public static void main(String[] args) {

        Customer customer1 =
                new Customer("C1", "Customer 1");

        Customer customer2 =
                new Customer("C2", "Customer 2");

        Customer customer3 =
                new Customer("C3", "Customer 3");

        Vehicle sedan =
                new Sedan("A");

        Vehicle suv =
                new SUV("B");

        rentVehicle(customer1, sedan, 3);

        rentVehicle(customer2, sedan, 2);

        returnVehicle(customer1, sedan);

        rentVehicle(customer3, suv, 5);
    }
}