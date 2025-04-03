package reservations;

import org.junit.Test;
import static org.junit.Assert.*;

public class EventTest {

    // Test constructor and the factory method (of)
    @Test
    public void testValidEvent() {
        Event event = Event.of(1, 10);
        assertEquals(1, event.getStartDate());
        assertEquals(10, event.getEndDate());
    }

    // Test constructor with invalid startDate (assertion failure)
    @Test(expected = AssertionError.class)
    public void testInvalidStartDate() {
        Event.of(0, 10);  // startDate is less than 1
    }

    // Test constructor with invalid endDate (assertion failure)
    @Test(expected = AssertionError.class)
    public void testInvalidEndDate() {
        Event.of(1, 367); // endDate exceeds 366
    }

    // Test constructor where endDate is less than startDate (assertion failure)
    @Test(expected = AssertionError.class)
    public void testEndBeforeStartDate() {
        Event.of(10, 5);  // endDate is before startDate
    }

    // Test the overlaps method where events do overlap
    @Test
    public void testOverlapsTrue() {
        Event event1 = Event.of(1, 10);
        Event event2 = Event.of(5, 15);
        assertTrue(event1.overlaps(event2)); // They overlap from 5 to 10
    }

    // Test the overlaps method where events do not overlap
    @Test
    public void testOverlapsFalse() {
        Event event1 = Event.of(1, 10);
        Event event2 = Event.of(11, 15);
        assertFalse(event1.overlaps(event2)); // No overlap
    }

    // Test the overlaps method where events are exactly consecutive but do not overlap
    @Test
    public void testOverlapsEdgeNoOverlap() {
        Event event1 = Event.of(1, 10);
        Event event2 = Event.of(11, 20);
        assertFalse(event1.overlaps(event2)); // They are consecutive but do not overlap
    }

    // Test the overlaps method where one event starts and ends exactly where another starts
    @Test
    public void testOverlapsEdgeOverlap() {
        Event event1 = Event.of(1, 10);
        Event event2 = Event.of(10, 20);
        assertTrue(event1.overlaps(event2)); // They overlap at the boundary (day 10)
    }

    // Test null argument in overlaps method
    @Test(expected = NullPointerException.class)
    public void testOverlapsNullArgument() {
        Event event1 = Event.of(1, 10);
        event1.overlaps(null);  // Should throw NullPointerException if the other event is null
    }
}
