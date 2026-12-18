package ru.davit.timetracker.report;

import org.junit.jupiter.api.Test;
import ru.davit.timetracker.model.Task;
import ru.davit.timetracker.model.TimeEntry;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class DailyReportStrategyTest {
    private final DailyReportStrategy strategy = new DailyReportStrategy();
    private Task task(long id, String name) { return new Task(id,name,LocalDateTime.now()); }
    private TimeEntry entry(long id,long taskId,LocalDate date,int hours) { var start=date.atTime(8,0); return new TimeEntry(id,taskId,start,start.plusHours(hours)); }

    @Test void includesEntriesOnlyFromSelectedDay() { var d=LocalDate.of(2026,12,18); var text=strategy.createReport(d,List.of(task(1,"Java")),List.of(entry(1,1,d,2),entry(2,1,d.minusDays(1),5))); assertTrue(text.contains("02:00:00")); assertFalse(text.contains("07:00:00")); }
    @Test void sumsSeveralEntriesForSameTask() { var d=LocalDate.now(); var text=strategy.createReport(d,List.of(task(1,"Read")),List.of(entry(1,1,d,1),entry(2,1,d,2))); assertTrue(text.contains("03:00:00")); }
    @Test void printsZeroForTaskWithoutEntries() { var text=strategy.createReport(LocalDate.now(),List.of(task(1,"Empty")),List.of()); assertTrue(text.contains("Empty: 00:00:00")); assertTrue(text.contains("Всего: 00:00:00")); }
    @Test void activeSessionIsIncludedUsingCurrentTime() { var d=LocalDate.now(); var start=LocalDateTime.now().minusHours(1); var text=strategy.createReport(d,List.of(task(1,"Active")),List.of(new TimeEntry(1,1,start,null))); assertTrue(text.contains("Active:")); assertFalse(text.contains("Всего: 00:00:00")); }
    @Test void emptyReportStillHasTotal() { var text=strategy.createReport(LocalDate.now(),List.of(),List.of()); assertTrue(text.contains("Всего: 00:00:00")); }
    @Test void totalsAreSeparatedByTask() { var d=LocalDate.now(); var text=strategy.createReport(d,List.of(task(1,"A"),task(2,"B")),List.of(entry(1,1,d,1),entry(2,2,d,3))); assertTrue(text.contains("A: 01:00:00")); assertTrue(text.contains("B: 03:00:00")); }
}
