package unit5;

public class Booking {
    private final String id;
    private final Event event;
    private final Seat seat;
    private final Customer customer;

    public Booking(String id, Event event, Seat seat, Customer customer) {
        this.id = id;
        this.event = event;
        this.seat = seat;
        this.customer = customer;
    }

    public String getId() { return id; }
    public Event getEvent() { return event; }
    public Seat getSeat() { return seat; }
    public Customer getCustomer() { return customer; }

    @Override
    public String toString() {
        return "Booking{" + "id='" + id + '\'' + ", event=" + event.getName() + ", seat=" + seat.getSeatNumber() + ", customer=" + customer.getName() + '}';
    }
}
