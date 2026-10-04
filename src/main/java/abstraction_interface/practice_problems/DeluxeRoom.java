package abstraction_interface.practice_problems;

public class DeluxeRoom extends Room {

    public DeluxeRoom(String roomNumber) {
        super(roomNumber);
    }

    @Override
    public double calculatePrice(int nights) {
        return nights * 180.0;
    }

    @Override
    public String getRoomType() {
        return "Deluxe Room";
    }
}
