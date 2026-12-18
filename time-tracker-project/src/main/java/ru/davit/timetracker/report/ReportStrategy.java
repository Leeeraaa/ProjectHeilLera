package ru.davit.timetracker.report;

import ru.davit.timetracker.model.Task;
import ru.davit.timetracker.model.TimeEntry;

import java.time.LocalDate;
import java.util.List;

public interface ReportStrategy {
    String createReport(LocalDate date, List<Task> tasks, List<TimeEntry> entries);
}
