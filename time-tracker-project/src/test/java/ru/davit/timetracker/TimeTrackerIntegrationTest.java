package ru.davit.timetracker;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.davit.timetracker.report.DailyReportFactory;
import ru.davit.timetracker.report.WeeklyReportFactory;
import ru.davit.timetracker.repository.JsonTrackerRepository;
import ru.davit.timetracker.service.TimeTrackerService;
import java.nio.file.Path;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class TimeTrackerIntegrationTest {
    @TempDir Path temp;
    @Test void createStartStopAndReloadPreservesTaskAndSession() throws Exception {
        var repo=new JsonTrackerRepository(temp.resolve("state/tracker.json")); var service=new TimeTrackerService(repo);
        var task=service.addTask("Course project"); service.start(task.getId()); service.stop();
        var afterRestart=new TimeTrackerService(repo);
        assertEquals(1,afterRestart.getTasks().size()); assertEquals("Course project",afterRestart.getTasks().get(0).getName());
        assertTrue(afterRestart.report(LocalDate.now(),new DailyReportFactory().createStrategy()).contains("Course project:"));
    }
    @Test void reportsWorkAfterDataHasBeenSaved() throws Exception {
        var repo=new JsonTrackerRepository(temp.resolve("tracker.json")); var service=new TimeTrackerService(repo);
        var task=service.addTask("Reading"); service.start(task.getId()); service.stop();
        assertTrue(service.report(LocalDate.now(),new DailyReportFactory().createStrategy()).contains("Reading:"));
        assertTrue(service.report(LocalDate.now(),new WeeklyReportFactory().createStrategy()).contains("Reading:"));
    }
    @Test void persistedActiveSessionCanBeStoppedAfterServiceRestart() throws Exception {
        var repo=new JsonTrackerRepository(temp.resolve("tracker.json")); var service=new TimeTrackerService(repo);
        var task=service.addTask("Active"); service.start(task.getId());
        var afterRestart=new TimeTrackerService(repo); var stopped=afterRestart.stop(); assertNotNull(stopped.getEndedAt());
    }
}
