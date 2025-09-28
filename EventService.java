package unit5;

import java.util.ArrayList;
import java.util.List;

public class EventService {
    private final List<Event> events = new ArrayList<>();

    public void addEvent(Event event) { events.add(event); }
    public Event getEventById(String id) {
        for (Event e : events) if (e.getId().equals(id)) return e;
        return null;
    }
    public List<Event> getAllEvents() { return events; }
}
