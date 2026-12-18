package ru.davit.timetracker.report;

import ru.davit.timetracker.model.Task;
import ru.davit.timetracker.model.TimeEntry;

import java.time.LocalDate;
import java.util.List;

public class DailyReportStrategy implements ReportStrategy {
    @Override
    public String createReport(LocalDate date, List<Task> tasks, List<TimeEntry> entries) {
        return ReportSupport.format(date, date, tasks, entries);
    }
}
