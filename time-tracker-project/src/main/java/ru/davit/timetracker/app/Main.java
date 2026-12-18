package ru.davit.timetracker.app;

import ru.davit.timetracker.cli.ConsoleApplication;
import ru.davit.timetracker.repository.JsonTrackerRepository;
import ru.davit.timetracker.service.TimeTrackerService;

import java.nio.file.Path;

public final class Main {
    private Main() { }

    public static void main(String[] args) {
        Path dataFile = Path.of("data", "time-tracker.json");
        try {
            var repository = new JsonTrackerRepository(dataFile);
            var service = new TimeTrackerService(repository);
            new ConsoleApplication(service).run();
        } catch (Exception exception) {
            System.err.println("Не удалось запустить тайм-трекер: " + exception.getMessage());
        }
    }
}
