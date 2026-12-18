package ru.davit.timetracker.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.davit.timetracker.model.Task;
import ru.davit.timetracker.model.TimeEntry;
import ru.davit.timetracker.model.TrackerData;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class JsonTrackerRepositoryTest {
    @TempDir Path temp;

    @Test void missingFileLoadsEmptyData() throws Exception { var repo = new JsonTrackerRepository(temp.resolve("new/data.json")); var data = repo.load(); assertTrue(data.getTasks().isEmpty()); assertTrue(data.getEntries().isEmpty()); }
    @Test void saveCreatesParentAndFile() throws Exception { var path = temp.resolve("nested/folder/data.json"); new JsonTrackerRepository(path).save(new TrackerData()); assertTrue(Files.exists(path)); }
    @Test void saveAndLoadRoundTripPreservesTaskAndTimeEntry() throws Exception {
        var at = LocalDateTime.of(2026, 12, 18, 8, 0); var data = new TrackerData();
        data.getTasks().add(new Task(1,"Учёба",at)); data.getEntries().add(new TimeEntry(1,1,at,at.plusMinutes(25)));
        var repo = new JsonTrackerRepository(temp.resolve("data.json")); repo.save(data); var loaded = repo.load();
        assertEquals("Учёба", loaded.getTasks().get(0).getName()); assertEquals(at, loaded.getTasks().get(0).getCreatedAt());
        assertEquals(at.plusMinutes(25), loaded.getEntries().get(0).getEndedAt());
    }
    @Test void secondSaveReplacesPreviousContent() throws Exception {
        var repo = new JsonTrackerRepository(temp.resolve("data.json")); var first = new TrackerData(); first.getTasks().add(new Task(1,"Old",LocalDateTime.now())); repo.save(first);
        var second = new TrackerData(); second.getTasks().add(new Task(2,"New",LocalDateTime.now())); repo.save(second);
        assertEquals("New", repo.load().getTasks().get(0).getName()); assertEquals(1, repo.load().getTasks().size());
    }
    @Test void invalidJsonIsReportedAsIoError() throws Exception { var path = temp.resolve("broken.json"); Files.writeString(path,"not json"); assertThrows(IOException.class, () -> new JsonTrackerRepository(path).load()); }
    @Test void loadExistingEmptyFileReturnsEmptyLists() throws Exception { var path=temp.resolve("empty.json"); var repo=new JsonTrackerRepository(path); repo.save(new TrackerData()); var loaded=repo.load(); assertTrue(loaded.getTasks().isEmpty()); assertTrue(loaded.getEntries().isEmpty()); }
    @Test void roundTripPreservesSeveralTasks() throws Exception { var data=new TrackerData(); for(int i=1;i<=5;i++) data.getTasks().add(new Task(i,"Task "+i,LocalDateTime.now())); var repo=new JsonTrackerRepository(temp.resolve("many.json")); repo.save(data); assertEquals(5,repo.load().getTasks().size()); }
}
