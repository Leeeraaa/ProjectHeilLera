package ru.davit.timetracker.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TrackerDataTest {
    @Test void defaultListsAreEmpty() { var d = new TrackerData(); assertTrue(d.getTasks().isEmpty()); assertTrue(d.getEntries().isEmpty()); }
    @Test void defaultListsAreIndependentBetweenInstances() { var a = new TrackerData(); var b = new TrackerData(); a.getTasks().add(new Task()); assertTrue(b.getTasks().isEmpty()); }
    @Test void taskListCanBeReplaced() { var d = new TrackerData(); var list = new ArrayList<Task>(); list.add(new Task(1,"A",null)); d.setTasks(list); assertEquals(list, d.getTasks()); }
    @Test void nullTaskListBecomesEmpty() { var d = new TrackerData(); d.setTasks(null); assertNotNull(d.getTasks()); assertTrue(d.getTasks().isEmpty()); }
    @Test void entryListCanBeReplacedAndNullResetsIt() { var d = new TrackerData(); var list = new ArrayList<TimeEntry>(); list.add(new TimeEntry()); d.setEntries(list); assertEquals(list, d.getEntries()); d.setEntries(null); assertTrue(d.getEntries().isEmpty()); }
}
