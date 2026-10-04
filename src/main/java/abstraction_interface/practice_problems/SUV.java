package abstraction_interface.practice_problems;

public class SUV extends Vehicle {

    public SUV(String vehicleId) {
        super(vehicleId);
    }

    @Override
    public double calculateRentalCharge(int days) {
        return days * 80.0;
    }

    @Override
    public String getVehicleType() {
        return "SUV";
    }
}