package abstraction_interface.practice_problems;

public class Sedan extends Vehicle {

    public Sedan(String vehicleId) {
        super(vehicleId);
    }

    @Override
    public double calculateRentalCharge(int days) {
        return days * 50.0;
    }

    @Override
    public String getVehicleType() {
        return "Sedan";
    }
}