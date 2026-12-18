package ru.davit.timetracker.model;

import java.util.ArrayList;
import java.util.List;

public class TrackerData {
    private List<Task> tasks = new ArrayList<>();
    private List<TimeEntry> entries = new ArrayList<>();

    public TrackerData() { }
    public List<Task> getTasks() { return tasks; }
    public void setTasks(List<Task> tasks) { this.tasks = tasks == null ? new ArrayList<>() : tasks; }
    public List<TimeEntry> getEntries() { return entries; }
    public void setEntries(List<TimeEntry> entries) { this.entries = entries == null ? new ArrayList<>() : entries; }
}
