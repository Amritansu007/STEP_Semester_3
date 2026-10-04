package abstraction_interface.assignment_problems;

public class PremiumSeat extends Seat {

    public PremiumSeat(String seatNumber) {
        super(seatNumber);
    }

    @Override
    public double getPrice() {
        return 250;
    }

    @Override
    public String getCategory() {
        return "Premium";
    }
}