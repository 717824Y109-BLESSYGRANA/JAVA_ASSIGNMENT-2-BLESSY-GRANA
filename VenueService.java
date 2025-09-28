package unit5;

import java.util.ArrayList;
import java.util.List;

public class VenueService {
    private final List<Venue> venues = new ArrayList<>();

    public void addVenue(Venue venue) { venues.add(venue); }

    public Venue getVenueById(String id) {
        for (Venue v : venues) if (v.getId().equals(id)) return v;
        return null;
    }

    public void displaySeatAvailability(Venue venue) {
        System.out.println("Seat Availability for Venue: " + venue.getName());
        for (Seat seat : venue.getSeats()) {
            System.out.println("Seat " + seat.getSeatNumber() + ": " + (seat.isBooked() ? "Booked" : "Available"));
        }
    }
}
