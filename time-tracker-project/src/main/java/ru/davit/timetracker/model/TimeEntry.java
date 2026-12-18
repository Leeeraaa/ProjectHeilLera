package ru.davit.timetracker.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.Duration;
import java.time.LocalDateTime;

public class TimeEntry {
    private long id;
    private long taskId;
    private LocalDateTime startedAt;
    private LocalDateTime endedAt;

    public TimeEntry() { }

    public TimeEntry(long id, long taskId, LocalDateTime startedAt, LocalDateTime endedAt) {
        this.id = id;
        this.taskId = taskId;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
    }

    public long durationSeconds(LocalDateTime now) {
        LocalDateTime end = endedAt == null ? now : endedAt;
        return Math.max(0, Duration.between(startedAt, end).getSeconds());
    }

    @JsonIgnore
    public boolean isActive() { return endedAt == null; }
    public void stop(LocalDateTime time) {
        if (!isActive()) throw new IllegalStateException("Сессия уже остановлена.");
        if (time.isBefore(startedAt)) throw new IllegalArgumentException("Время остановки раньше начала.");
        endedAt = time;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public long getTaskId() { return taskId; }
    public void setTaskId(long taskId) { this.taskId = taskId; }
    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }
    public LocalDateTime getEndedAt() { return endedAt; }
    public void setEndedAt(LocalDateTime endedAt) { this.endedAt = endedAt; }
}
