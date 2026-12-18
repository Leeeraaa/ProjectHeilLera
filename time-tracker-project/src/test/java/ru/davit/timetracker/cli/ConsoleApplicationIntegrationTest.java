package ru.davit.timetracker.cli;

import org.junit.jupiter.api.Test;
import ru.davit.timetracker.service.TimeTrackerService;
import ru.davit.timetracker.support.InMemoryTrackerRepository;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.*;

class ConsoleApplicationIntegrationTest {
    private String runWithInput(String input) throws Exception {
        var originalIn=System.in; var originalOut=System.out; var output=new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output,true,StandardCharsets.UTF_8));
            new ConsoleApplication(new TimeTrackerService(new InMemoryTrackerRepository())).run();
            return output.toString(StandardCharsets.UTF_8);
        } finally { System.setIn(originalIn); System.setOut(originalOut); }
    }
    @Test void createTaskAndListItThroughMenu() throws Exception { var out=runWithInput("1\nStudy\n2\n0\n"); assertTrue(out.contains("Создана задача №1: Study")); assertTrue(out.contains("1. Study")); }
    @Test void startAndStopTimerThroughMenu() throws Exception { var out=runWithInput("1\nJava\n3\n1\n4\n0\n"); assertTrue(out.contains("Учёт времени начат.")); assertTrue(out.contains("Учёт остановлен.")); }
    @Test void invalidCommandAndStopWithoutSessionShowErrors() throws Exception { var out=runWithInput("9\n4\n0\n"); assertTrue(out.contains("Выберите пункт меню")); assertTrue(out.contains("Сейчас нет активной сессии.")); }
    @Test void dailyAndWeeklyReportsCanBeSelected() throws Exception { var out=runWithInput("1\nTask\n5\n\n6\n\n0\n"); assertEquals(2,out.split("Отчёт с ",-1).length-1); }
    @Test void invalidDateIsReportedAndMenuContinues() throws Exception { var out=runWithInput("5\nnot-a-date\n0\n"); assertTrue(out.contains("Введите дату в формате ГГГГ-ММ-ДД.")); assertTrue(out.contains("Работа завершена.")); }
    @Test void startingUnknownTaskShowsError() throws Exception { var out=runWithInput("3\n999\n0\n"); assertTrue(out.contains("Задача с таким номером не найдена.")); }
}
