package unit5;

import java.util.ArrayList;
import java.util.List;

public class Venue {
    private final String id;
    private final String name;
    private final int totalSeats;
    private final List<Seat> seats;

    public Venue(String id, String name, int totalSeats) {
        this.id = id;
        this.name = name;
        this.totalSeats = totalSeats;
        this.seats = new ArrayList<>();
        for (int i = 1; i <= totalSeats; i++) {
            seats.add(new Seat(i));
        }
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getTotalSeats() { return totalSeats; }
    public List<Seat> getSeats() { return seats; }

    @Override
    public String toString() {
        return "Venue{" + "id='" + id + '\'' + ", name='" + name + '\'' + ", totalSeats=" + totalSeats + '}';
    }
}
