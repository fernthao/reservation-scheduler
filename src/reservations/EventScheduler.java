package reservations;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class EventScheduler {
    private final List<Event> events;

    private EventScheduler(List<Event> events) {
        assert events != null;
        this.events = events;
    }

    public static EventScheduler of (List<Event> events) {
        Objects.requireNonNull(events);
        return new EventScheduler(events);
    }

    public List<Event> detectOverlaps() {
        Objects.requireNonNull(events);

        List<Event> overlappingEvents = new ArrayList<>();
        for (int i = 0; i < events.size(); i++) {
            for (int j = i + 1; j < events.size(); j++) {
                if (events.get(i).overlaps(events.get(j))) {
                    overlappingEvents.add(events.get(i));
                    overlappingEvents.add(events.get(j));
                }
            }
        }
        return overlappingEvents;
    }
}

