package abstraction_interface.practice_problems;

public class StandardRoom extends Room {

    public StandardRoom(String roomNumber) {
        super(roomNumber);
    }

    @Override
    public double calculatePrice(int nights) {
        return nights * 100.0;
    }

    @Override
    public String getRoomType() {
        return "Standard Room";
    }
}