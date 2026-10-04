package abstraction_interface.assignment_problems;

public class RegularSeat extends Seat {

    public RegularSeat(String seatNumber) {
        super(seatNumber);
    }

    @Override
    public double getPrice() {
        return 150;
    }

    @Override
    public String getCategory() {
        return "Regular";
    }
}