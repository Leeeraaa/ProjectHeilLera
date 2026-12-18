package ru.davit.timetracker.report;

import ru.davit.timetracker.model.Task;
import ru.davit.timetracker.model.TimeEntry;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

public class WeeklyReportStrategy implements ReportStrategy {
    @Override
    public String createReport(LocalDate date, List<Task> tasks, List<TimeEntry> entries) {
        LocalDate monday = date.with(DayOfWeek.MONDAY);
        return ReportSupport.format(monday, monday.plusDays(6), tasks, entries);
    }
}
