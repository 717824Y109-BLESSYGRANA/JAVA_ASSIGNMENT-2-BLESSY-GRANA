package unit5;

import java.time.LocalDateTime;

public class Event {
    private final String id;
    private final String name;
    private final Venue venue;
    private final LocalDateTime dateTime;

    public Event(String id, String name, Venue venue, LocalDateTime dateTime) {
        this.id = id;
        this.name = name;
        this.venue = venue;
        this.dateTime = dateTime;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Venue getVenue() { return venue; }
    public LocalDateTime getDateTime() { return dateTime; }

    @Override
    public String toString() {
        return "Event{" + "id='" + id + '\'' + ", name='" + name + '\'' + ", venue=" + venue.getName() + ", dateTime=" + dateTime + '}';
    }
}
