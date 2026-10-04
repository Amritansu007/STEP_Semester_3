package abstraction_interface.assignment_problems;

import java.util.HashSet;
import java.util.Set;

public class Show {
    private String showTime;
    private boolean started;
    private Set<String> bookedSeats;

    public Show(String showTime) {
        this.showTime = showTime;
        this.started = false;
        this.bookedSeats = new HashSet<>();
    }

    public String getShowTime() {
        return showTime;
    }

    public boolean isStarted() {
        return started;
    }

    public void startShow() {
        started = true;
    }

    public boolean isSeatAvailable(String seatNumber) {
        return !bookedSeats.contains(seatNumber);
    }

    public void bookSeat(String seatNumber) {
        bookedSeats.add(seatNumber);
    }

    public void releaseSeat(String seatNumber) {
        bookedSeats.remove(seatNumber);
    }
}