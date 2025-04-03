package reservations;

import org.junit.Test;

import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.List;

public class EventSchedulerTest {
    @Test
    public void testDetectOverlaps_NoOverlaps() {
        List<Event> events = Arrays.asList(
            Event.of(1, 5),
            Event.of(6, 10),
            Event.of(11, 15)
        );
        EventScheduler scheduler = EventScheduler.of(events);
        List<Event> overlaps = scheduler.detectOverlaps();
        assertTrue(overlaps.isEmpty());
    }

    @Test
    public void testDetectOverlaps_WithOverlaps() {
        List<Event> events = Arrays.asList(
            Event.of(1, 5),
            Event.of(4, 10),
            Event.of(8, 12)
        );
        EventScheduler scheduler = EventScheduler.of(events);
        List<Event> overlaps = scheduler.detectOverlaps();
        assertFalse(overlaps.isEmpty());
        assertEquals(4, overlaps.size());
    }

    @Test
    public void testDetectOverlaps_SingleEvent() {
        List<Event> events = Arrays.asList(Event.of(1, 10));
        EventScheduler scheduler = EventScheduler.of(events);
        List<Event> overlaps = scheduler.detectOverlaps();
        assertTrue(overlaps.isEmpty());
    }

    @Test
    public void testDetectOverlaps_EmptyList() {
        List<Event> events = Arrays.asList();
        EventScheduler scheduler = EventScheduler.of(events);
        List<Event> overlaps = scheduler.detectOverlaps();
        assertTrue(overlaps.isEmpty());
    }
}
