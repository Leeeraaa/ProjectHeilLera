package ru.davit.timetracker.support;

import ru.davit.timetracker.model.TrackerData;
import ru.davit.timetracker.repository.TrackerRepository;

import java.io.IOException;

public class InMemoryTrackerRepository implements TrackerRepository {
    private TrackerData data = new TrackerData();
    private int saveCount;

    @Override public TrackerData load() { return data; }
    @Override public void save(TrackerData data) throws IOException { this.data = data; saveCount++; }
    public int getSaveCount() { return saveCount; }
}
