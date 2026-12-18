package ru.davit.timetracker.report;

import org.junit.jupiter.api.Test;
import ru.davit.timetracker.model.Task;
import ru.davit.timetracker.model.TimeEntry;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class WeeklyReportStrategyTest {
    private final WeeklyReportStrategy strategy = new WeeklyReportStrategy();
    private TimeEntry entry(long id,LocalDate day,int hours) { var start=day.atTime(8,0); return new TimeEntry(id,1,start,start.plusHours(hours)); }
    @Test void reportShowsMondayToSundayRange() { var date=LocalDate.of(2026,12,16); var text=strategy.createReport(date,List.of(),List.of()); assertTrue(text.contains("2026-12-14")); assertTrue(text.contains("2026-12-20")); }
    @Test void includesMondayAndSundayEntries() { var mon=LocalDate.of(2026,12,14); var sun=mon.plusDays(6); var t=new Task(1,"Work",LocalDateTime.now()); var text=strategy.createReport(mon.plusDays(2),List.of(t),List.of(entry(1,mon,1),entry(2,sun,2))); assertTrue(text.contains("03:00:00")); }
    @Test void excludesPreviousSunday() { var monday=LocalDate.of(2026,12,14); var t=new Task(1,"Work",LocalDateTime.now()); var text=strategy.createReport(monday,List.of(t),List.of(entry(1,monday.minusDays(1),4))); assertTrue(text.contains("Work: 00:00:00")); }
    @Test void excludesFollowingMonday() { var monday=LocalDate.of(2026,12,14); var t=new Task(1,"Work",LocalDateTime.now()); var text=strategy.createReport(monday,List.of(t),List.of(entry(1,monday.plusDays(7),4))); assertTrue(text.contains("Work: 00:00:00")); }
    @Test void anyDateWithinWeekSelectsSamePeriod() { var monday=LocalDate.of(2026,12,14); var t=new Task(1,"Work",LocalDateTime.now()); var a=strategy.createReport(monday,List.of(t),List.of()); var b=strategy.createReport(monday.plusDays(4),List.of(t),List.of()); assertEquals(a,b); }
    @Test void weeklyTotalsAreGroupedByTask() { var monday=LocalDate.of(2026,12,14); var a=new Task(1,"A",LocalDateTime.now()); var b=new Task(2,"B",LocalDateTime.now()); var text=strategy.createReport(monday,List.of(a,b),List.of(entry(1,monday,1),new TimeEntry(2,2,monday.atTime(9,0),monday.atTime(11,0)))); assertTrue(text.contains("A: 01:00:00")); assertTrue(text.contains("B: 02:00:00")); }
}
