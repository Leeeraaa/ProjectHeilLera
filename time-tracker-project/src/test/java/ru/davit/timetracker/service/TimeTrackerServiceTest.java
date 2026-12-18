package ru.davit.timetracker.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import ru.davit.timetracker.report.DailyReportStrategy;
import ru.davit.timetracker.support.InMemoryTrackerRepository;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TimeTrackerServiceTest {
    private InMemoryTrackerRepository repository;
    private TimeTrackerService service;
    @BeforeEach void setUp() throws Exception { repository=new InMemoryTrackerRepository(); service=new TimeTrackerService(repository); }

    @ParameterizedTest @ValueSource(strings={"Java","Math","Reading","Lab work","Project"})
    void addTaskAcceptsDifferentNames(String name) { assertEquals(name,service.addTask(name).getName()); assertEquals(1,repository.getSaveCount()); }
    @ParameterizedTest @NullAndEmptySource @ValueSource(strings={" ","   ","	"})
    void addTaskRejectsBlankNames(String name) { assertThrows(IllegalArgumentException.class,()->service.addTask(name)); }
    @Test void addTaskTrimsOuterSpaces() { assertEquals("Study",service.addTask("  Study  ").getName()); }
    @Test void taskIdsIncrease() { assertEquals(1,service.addTask("A").getId()); assertEquals(2,service.addTask("B").getId()); }

    @ParameterizedTest @ValueSource(strings={"A","B","C","D","E"})
    void startCreatesActiveEntryForSelectedTask(String name) { var task=service.addTask(name); var entry=service.start(task.getId()); assertEquals(task.getId(),entry.getTaskId()); assertTrue(entry.isActive()); }
    @ParameterizedTest @ValueSource(longs={-1,0,2,50,999})
    void startRejectsUnknownTask(long id) { assertThrows(IllegalArgumentException.class,()->service.start(id)); }
    @Test void startRejectsSecondActiveSession() { var task=service.addTask("A"); service.start(task.getId()); assertThrows(IllegalStateException.class,()->service.start(task.getId())); }
    @ParameterizedTest @ValueSource(ints={1,2,3,4,5})
    void getTasksReturnsAllTasksInIdOrder(int count) { for(int i=1;i<=count;i++) service.addTask("Task "+i); assertEquals(count,service.getTasks().size()); assertEquals(java.util.stream.LongStream.rangeClosed(1,count).boxed().toList(),service.getTasks().stream().map(t->t.getId()).toList()); }

    @Test void stopWithoutActiveEntryFails() { assertThrows(IllegalStateException.class,service::stop); }
    @ParameterizedTest @ValueSource(strings={"One","Two","Three","Four","Five"})
    void stopClosesActiveSession(String name) { var task=service.addTask(name); service.start(task.getId()); var result=service.stop(); assertFalse(result.isActive()); assertNotNull(result.getEndedAt()); }
    @Test void stopPersistsTheChangedData() { var task=service.addTask("A"); service.start(task.getId()); int before=repository.getSaveCount(); service.stop(); assertEquals(before+1,repository.getSaveCount()); }

    @Test void reportUsesProvidedStrategyAndDate() { var task=service.addTask("A"); var result=service.report(LocalDate.now(),new DailyReportStrategy()); assertTrue(result.contains("A:")); }
    @Test void reportWithNoTasksShowsZeroTotal() { assertTrue(service.report(LocalDate.now(),new DailyReportStrategy()).contains("Всего: 00:00:00")); }
    @ParameterizedTest @ValueSource(longs={-2,-1,0,1,2})
    void reportUsesRequestedDate(long offset) { var date=LocalDate.now().plusDays(offset); assertTrue(service.report(date,new DailyReportStrategy()).contains(date.toString())); }
}
