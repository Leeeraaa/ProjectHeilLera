package ru.davit.timetracker.report;

import ru.davit.timetracker.model.Task;
import ru.davit.timetracker.model.TimeEntry;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

final class ReportSupport {
    private ReportSupport() { }

    static String format(LocalDate from, LocalDate to, List<Task> tasks, List<TimeEntry> entries) {
        Map<Long, Long> totals = entries.stream()
                .filter(entry -> {
                    LocalDate day = entry.getStartedAt().toLocalDate();
                    return !day.isBefore(from) && !day.isAfter(to);
                })
                .collect(Collectors.groupingBy(TimeEntry::getTaskId,
                        Collectors.summingLong(entry -> entry.durationSeconds(LocalDateTime.now()))));

        StringBuilder report = new StringBuilder("Отчёт с ").append(from).append(" по ").append(to).append('\n');
        long total = 0;
        for (Task task : tasks) {
            long seconds = totals.getOrDefault(task.getId(), 0L);
            total += seconds;
            report.append("- ").append(task.getName()).append(": ").append(formatDuration(seconds)).append('\n');
        }
        report.append("Всего: ").append(formatDuration(total));
        return report.toString();
    }

    static String formatDuration(long seconds) {
        long hours = seconds / 3600;
        long minutes = (seconds % 3600) / 60;
        long remainder = seconds % 60;
        return String.format("%02d:%02d:%02d", hours, minutes, remainder);
    }
}
