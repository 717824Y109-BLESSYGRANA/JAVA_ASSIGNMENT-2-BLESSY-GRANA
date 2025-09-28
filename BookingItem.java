package unit5;

public class BookingItem {
    private Seat seat;
    private Event event;

    public BookingItem(Seat seat, Event event) {
        this.seat = seat;
        this.event = event;
    }

    public Seat getSeat() {
        return seat;
    }

    public Event getEvent() {
        return event;
    }
}