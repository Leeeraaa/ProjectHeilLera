package ru.davit.timetracker.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class TimeEntryTest {
    private final LocalDateTime start = LocalDateTime.of(2026, 12, 18, 9, 0);

    @Test void newEntryIsActive() { assertTrue(new TimeEntry(1, 2, start, null).isActive()); }
    @Test void entryWithEndTimeIsNotActive() { assertFalse(new TimeEntry(1, 2, start, start.plusMinutes(5)).isActive()); }
    @Test void durationForCompletedEntryIsCalculatedInSeconds() { var e = new TimeEntry(1, 2, start, start.plusHours(1).plusMinutes(2).plusSeconds(3)); assertEquals(3723, e.durationSeconds(start.plusDays(1))); }
    @Test void activeDurationUsesSuppliedCurrentTime() { var e = new TimeEntry(1, 2, start, null); assertEquals(600, e.durationSeconds(start.plusMinutes(10))); }
    @Test void negativeDurationIsClampedToZero() { var e = new TimeEntry(1, 2, start, start.minusSeconds(1)); assertEquals(0, e.durationSeconds(start)); }
    @Test void stopClosesAnActiveEntry() { var e = new TimeEntry(1, 2, start, null); e.stop(start.plusMinutes(2)); assertFalse(e.isActive()); assertEquals(start.plusMinutes(2), e.getEndedAt()); }
    @Test void stoppingTwiceIsRejected() { var e = new TimeEntry(1, 2, start, null); e.stop(start.plusMinutes(1)); assertThrows(IllegalStateException.class, () -> e.stop(start.plusMinutes(2))); }
    @Test void stoppingBeforeStartIsRejected() { var e = new TimeEntry(1, 2, start, null); assertThrows(IllegalArgumentException.class, () -> e.stop(start.minusSeconds(1))); }
}
