package ru.davit.timetracker.repository;

import ru.davit.timetracker.model.TrackerData;

import java.io.IOException;

public interface TrackerRepository {
    TrackerData load() throws IOException;
    void save(TrackerData data) throws IOException;
}
