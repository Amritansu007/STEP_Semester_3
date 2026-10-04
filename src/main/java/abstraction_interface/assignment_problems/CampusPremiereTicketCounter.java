package abstraction_interface.assignment_problems;

import java.util.ArrayList;
import java.util.List;

public class CampusPremiereTicketCounter {

    public static Booking bookSeats(
            Customer customer,
            Show show,
            List<Seat> seats) {

        if (seats.isEmpty()) {
            System.out.println(
                    "Cannot create booking without seats."
            );
            return null;
        }

        if (seats.size() > 6) {
            System.out.println(
                    "Cannot book more than 6 seats."
            );
            return null;
        }

        for (Seat seat : seats) {
            if (!show.isSeatAvailable(
                    seat.getSeatNumber())) {

                System.out.println(
                        "Seat "
                                + seat.getSeatNumber()
                                + " is already booked for this show."
                );

                return null;
            }
        }

        for (Seat seat : seats) {
            show.bookSeat(seat.getSeatNumber());
        }

        Booking booking =
                new Booking(customer, show, seats);

        System.out.println(
                "Booking confirmed for "
                        + customer.getName()
                        + ": "
                        + booking.getSeatNumbers()
        );

        System.out.printf(
                "Total: ₹%.2f%n",
                booking.getTotal()
        );

        return booking;
    }

    public static void main(String[] args) {

        Customer asha =
                new Customer("Asha");

        Customer ravi =
                new Customer("Ravi");

        Customer neha =
                new Customer("Neha");

        Show show =
                new Show("7 PM");

        List<Seat> ashaSeats =
                new ArrayList<>();

        ashaSeats.add(
                new RegularSeat("A1")
        );

        ashaSeats.add(
                new RegularSeat("A2")
        );

        ashaSeats.add(
                new PremiumSeat("F5")
        );

        Booking ashaBooking =
                bookSeats(
                        asha,
                        show,
                        ashaSeats
                );

        List<Seat> raviA2 =
                new ArrayList<>();

        raviA2.add(
                new RegularSeat("A2")
        );

        bookSeats(
                ravi,
                show,
                raviA2
        );

        List<Seat> raviR1 =
                new ArrayList<>();

        raviR1.add(
                new ReclinerSeat("R1")
        );

        bookSeats(
                ravi,
                show,
                raviR1
        );

        if (ashaBooking != null) {
            ashaBooking.cancel();
        }

        List<Seat> nehaA2 =
                new ArrayList<>();

        nehaA2.add(
                new RegularSeat("A2")
        );

        bookSeats(
                neha,
                show,
                nehaA2
        );
    }
}