package ru.davit.timetracker.report;

import org.junit.jupiter.api.Test;
import ru.davit.timetracker.model.Task;
import ru.davit.timetracker.model.TimeEntry;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ReportFactoriesTest {
    private final LocalDate monday=LocalDate.of(2026,12,14);
    private Task task() { return new Task(1,"Work",LocalDateTime.now()); }
    private TimeEntry entry(LocalDate date,int hours) { var start=date.atTime(8,0); return new TimeEntry(1,1,start,start.plusHours(hours)); }

    @Test void dailyFactoryCreatesDailyStrategy() { assertInstanceOf(DailyReportStrategy.class,new DailyReportFactory().createStrategy()); }
    @Test void dailyFactoryCreatesIndependentStrategies() { var f=new DailyReportFactory(); assertNotSame(f.createStrategy(),f.createStrategy()); }
    @Test void dailyFactoryStrategyUsesSameStartAndEndDate() { var text=new DailyReportFactory().createStrategy().createReport(monday,List.of(),List.of()); assertTrue(text.contains(monday+" по "+monday)); }
    @Test void dailyFactoryStrategyIncludesOnlyRequestedDate() { var text=new DailyReportFactory().createStrategy().createReport(monday,List.of(task()),List.of(entry(monday,1),entry(monday.plusDays(1),4))); assertTrue(text.contains("01:00:00")); assertFalse(text.contains("05:00:00")); }
    @Test void dailyFactoryStrategyHandlesEmptyData() { assertTrue(new DailyReportFactory().createStrategy().createReport(monday,List.of(),List.of()).contains("Всего: 00:00:00")); }

    @Test void weeklyFactoryCreatesWeeklyStrategy() { assertInstanceOf(WeeklyReportStrategy.class,new WeeklyReportFactory().createStrategy()); }
    @Test void weeklyFactoryCreatesIndependentStrategies() { var f=new WeeklyReportFactory(); assertNotSame(f.createStrategy(),f.createStrategy()); }
    @Test void weeklyFactoryStrategySelectsMondayThroughSunday() { var text=new WeeklyReportFactory().createStrategy().createReport(monday.plusDays(3),List.of(),List.of()); assertTrue(text.contains(monday.toString())); assertTrue(text.contains(monday.plusDays(6).toString())); }
    @Test void weeklyFactoryStrategyIncludesWeekBoundaryEntries() { var text=new WeeklyReportFactory().createStrategy().createReport(monday.plusDays(3),List.of(task()),List.of(entry(monday,1),entry(monday.plusDays(6),2))); assertTrue(text.contains("03:00:00")); }
    @Test void weeklyFactoryStrategyHandlesEmptyData() { assertTrue(new WeeklyReportFactory().createStrategy().createReport(monday,List.of(),List.of()).contains("Всего: 00:00:00")); }
}
