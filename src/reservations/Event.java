package reservations;

import java.util.Objects;

class Event {
    private final int startDate;
    private final int endDate;

    private Event(int startDate, int endDate) {
        assert startDate >= 1 && startDate <= 366;
        assert endDate >= startDate && endDate >= 1 && endDate <= 366;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static Event of (int startDate, int endDate) {
        return new Event(startDate, endDate);
    }
    
    public int getStartDate() {
        return startDate;
    }

    public int getEndDate() {
        return endDate;
    }

    public boolean overlaps(Event other) {
        Objects.requireNonNull(other);
        return this.startDate <= other.endDate && other.startDate <= this.endDate;
    }
}

