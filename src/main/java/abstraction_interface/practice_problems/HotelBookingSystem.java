package abstraction_interface.practice_problems;

public class HotelBookingSystem {

    public static Booking bookRoom(
            Guest guest,
            Room room,
            int nights) {

        if (!room.isAvailable()) {
            System.out.println(
                    room.getRoomType()
                            + " "
                            + room.getRoomNumber()
                            + " is unavailable."
            );
            return null;
        }

        room.setAvailable(false);

        Booking booking =
                new Booking(guest, room, nights);

        System.out.println(
                "Booking created for "
                        + guest.getName()
                        + " in "
                        + room.getRoomType()
                        + " "
                        + room.getRoomNumber()
        );

        System.out.printf(
                "Total price: $%.2f%n",
                booking.getTotalPrice()
        );

        return booking;
    }

    public static void main(String[] args) {

        Guest guest1 =
                new Guest("G1", "Guest 1");

        Guest guest2 =
                new Guest("G2", "Guest 2");

        Room standard =
                new StandardRoom("101");

        Room deluxe =
                new DeluxeRoom("201");

        Booking booking =
                bookRoom(guest1, standard, 3);

        bookRoom(guest2, standard, 2);

        if (booking != null) {
            booking.cancel();
        }

        bookRoom(guest2, deluxe, 2);
    }
}