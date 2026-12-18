package ru.davit.timetracker.service;

import ru.davit.timetracker.model.Task;
import ru.davit.timetracker.model.TimeEntry;
import ru.davit.timetracker.model.TrackerData;
import ru.davit.timetracker.report.ReportStrategy;
import ru.davit.timetracker.repository.TrackerRepository;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public class TimeTrackerService {
    private final TrackerRepository repository;
    private final TrackerData data;

    public TimeTrackerService(TrackerRepository repository) throws IOException {
        this.repository = repository;
        this.data = repository.load();
    }

    public Task addTask(String name) {
        String cleaned = name == null ? "" : name.trim();
        if (cleaned.isEmpty()) throw new IllegalArgumentException("Название задачи не должно быть пустым.");
        long id = data.getTasks().stream().mapToLong(Task::getId).max().orElse(0) + 1;
        Task task = new Task(id, cleaned, LocalDateTime.now());
        data.getTasks().add(task);
        persist();
        return task;
    }

    public List<Task> getTasks() {
        return data.getTasks().stream().sorted(Comparator.comparingLong(Task::getId)).toList();
    }

    public TimeEntry start(long taskId) {
        if (data.getEntries().stream().anyMatch(TimeEntry::isActive)) {
            throw new IllegalStateException("Сначала остановите текущую сессию.");
        }
        getTask(taskId);
        long id = data.getEntries().stream().mapToLong(TimeEntry::getId).max().orElse(0) + 1;
        TimeEntry entry = new TimeEntry(id, taskId, LocalDateTime.now(), null);
        data.getEntries().add(entry);
        persist();
        return entry;
    }

    public TimeEntry stop() {
        TimeEntry active = data.getEntries().stream().filter(TimeEntry::isActive).findFirst()
                .orElseThrow(() -> new IllegalStateException("Сейчас нет активной сессии."));
        active.stop(LocalDateTime.now());
        persist();
        return active;
    }

    public String report(LocalDate date, ReportStrategy strategy) {
        return strategy.createReport(date, getTasks(), List.copyOf(data.getEntries()));
    }

    private Task getTask(long id) {
        return data.getTasks().stream().filter(task -> task.getId() == id).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Задача с таким номером не найдена."));
    }

    private void persist() {
        try { repository.save(data); }
        catch (IOException exception) { throw new IllegalStateException("Не удалось сохранить данные: " + exception.getMessage(), exception); }
    }
}
