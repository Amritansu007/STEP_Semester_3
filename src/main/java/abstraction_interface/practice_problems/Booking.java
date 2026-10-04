package abstraction_interface.practice_problems;

public class Booking {
    private Guest guest;
    private Room room;
    private int nights;
    private boolean cancelled;

    public Booking(Guest guest, Room room, int nights) {
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        this.cancelled = false;
    }

    public double getTotalPrice() {
        return room.calculatePrice(nights);
    }

    public void cancel() {
        if (cancelled) {
            System.out.println("Booking is already cancelled.");
            return;
        }

        cancelled = true;
        room.setAvailable(true);

        System.out.println(
                "Booking for " + guest.getName()
                        + " cancelled successfully."
        );
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public Room getRoom() {
        return room;
    }

    public Guest getGuest() {
        return guest;
    }
}