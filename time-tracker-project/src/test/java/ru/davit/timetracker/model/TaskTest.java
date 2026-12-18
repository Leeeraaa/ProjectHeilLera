package ru.davit.timetracker.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {
    @Test void constructorStoresAllValues() {
        var created = LocalDateTime.of(2026, 12, 18, 9, 30);
        var task = new Task(7, "Java", created);
        assertAll(() -> assertEquals(7, task.getId()), () -> assertEquals("Java", task.getName()), () -> assertEquals(created, task.getCreatedAt()));
    }

    @Test void noArgConstructorCanBePopulated() {
        var task = new Task(); task.setId(1); task.setName("Study");
        var created = LocalDateTime.of(2026, 1, 1, 0, 0); task.setCreatedAt(created);
        assertEquals(new Task(1, "Study", created).getName(), task.getName());
        assertEquals(1, task.getId()); assertEquals(created, task.getCreatedAt());
    }

    @Test void idCanBeChanged() { var task = new Task(1, "A", LocalDateTime.MIN); task.setId(2); assertEquals(2, task.getId()); }
    @Test void nameCanBeChanged() { var task = new Task(1, "A", LocalDateTime.MIN); task.setName("B"); assertEquals("B", task.getName()); }
    @Test void creationTimeCanBeChanged() { var t = LocalDateTime.now(); var task = new Task(); task.setCreatedAt(t); assertEquals(t, task.getCreatedAt()); }
}
