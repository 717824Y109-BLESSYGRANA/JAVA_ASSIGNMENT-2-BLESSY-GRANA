package unit5;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BookingService {
    private final List<Booking> bookings = new ArrayList<>();

    public Booking bookSeat(Event event, int seatNumber, Customer customer) throws SeatUnavailableException {
        Seat seat = null;
        for (Seat s : event.getVenue().getSeats()) {
            if (s.getSeatNumber() == seatNumber) { seat = s; break; }
        }
        if (seat == null) throw new SeatUnavailableException("Invalid seat number!");
        if (seat.isBooked()) throw new SeatUnavailableException("Seat already booked!");
        seat.setBooked(true);

        Booking booking = new Booking(UUID.randomUUID().toString(), event, seat, customer);
        bookings.add(booking);
        return booking;
    }

    public boolean cancelBooking(String bookingId) {
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            if (b.getId().equals(bookingId)) {
                b.getSeat().setBooked(false);
                bookings.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Booking> getAllBookings() { return new ArrayList<>(bookings); }
}
