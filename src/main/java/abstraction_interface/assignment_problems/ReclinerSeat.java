package abstraction_interface.assignment_problems;

public class ReclinerSeat extends Seat {

    public ReclinerSeat(String seatNumber) {
        super(seatNumber);
    }

    @Override
    public double getPrice() {
        return 400;
    }

    @Override
    public String getCategory() {
        return "Recliner";
    }
}
