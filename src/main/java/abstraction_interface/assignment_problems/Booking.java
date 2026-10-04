package abstraction_interface.assignment_problems;

import java.util.ArrayList;
import java.util.List;

public class Booking {
    private Customer customer;
    private Show show;
    private List<Seat> seats;
    private boolean cancelled;

    public Booking(
            Customer customer,
            Show show,
            List<Seat> seats) {

        this.customer = customer;
        this.show = show;
        this.seats = new ArrayList<>(seats);
        this.cancelled = false;
    }

    public double getTotal() {
        double total = 0;

        for (Seat seat : seats) {
            total += seat.getPrice();
        }

        return total;
    }

    public void cancel() {
        if (cancelled) {
            System.out.println("Booking is already cancelled.");
            return;
        }

        if (show.isStarted()) {
            System.out.println(
                    "Cannot cancel booking after the show has started."
            );
            return;
        }

        for (Seat seat : seats) {
            show.releaseSeat(seat.getSeatNumber());
        }

        cancelled = true;

        System.out.println(
                "Booking cancelled for "
                        + customer.getName()
        );

        System.out.println(
                "Seats released: " + getSeatNumbers()
        );
    }

    public String getSeatNumbers() {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < seats.size(); i++) {
            if (i > 0) {
                result.append(", ");
            }

            result.append(seats.get(i).getSeatNumber());
        }

        return result.toString();
    }
}