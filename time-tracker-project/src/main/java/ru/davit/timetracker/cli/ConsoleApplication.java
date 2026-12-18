package ru.davit.timetracker.cli;

import ru.davit.timetracker.model.Task;
import ru.davit.timetracker.report.DailyReportFactory;
import ru.davit.timetracker.report.ReportFactory;
import ru.davit.timetracker.report.WeeklyReportFactory;
import ru.davit.timetracker.service.TimeTrackerService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ConsoleApplication {
    private final TimeTrackerService service;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleApplication(TimeTrackerService service) { this.service = service; }

    public void run() {
        System.out.println("Тайм-трекер запущен.");
        while (true) {
            printMenu();
            String command = scanner.nextLine().trim();
            try {
                switch (command) {
                    case "1" -> addTask();
                    case "2" -> listTasks();
                    case "3" -> start();
                    case "4" -> stop();
                    case "5" -> showReport(new DailyReportFactory());
                    case "6" -> showReport(new WeeklyReportFactory());
                    case "0" -> { System.out.println("Работа завершена."); return; }
                    default -> System.out.println("Выберите пункт меню от 0 до 6.");
                }
            } catch (IllegalArgumentException | IllegalStateException exception) {
                System.out.println("Ошибка: " + exception.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1 - создать задачу");
        System.out.println("2 - список задач");
        System.out.println("3 - начать учёт");
        System.out.println("4 - остановить учёт");
        System.out.println("5 - отчёт за день");
        System.out.println("6 - отчёт за неделю");
        System.out.println("0 - выход");
        System.out.print("Команда: ");
    }

    private void addTask() {
        System.out.print("Название задачи: ");
        Task task = service.addTask(scanner.nextLine());
        System.out.println("Создана задача №" + task.getId() + ": " + task.getName());
    }

    private void listTasks() {
        if (service.getTasks().isEmpty()) { System.out.println("Список задач пуст."); return; }
        service.getTasks().forEach(task -> System.out.println(task.getId() + ". " + task.getName()));
    }

    private void start() {
        listTasks();
        System.out.print("Номер задачи: ");
        long id = readLong();
        service.start(id);
        System.out.println("Учёт времени начат.");
    }

    private void stop() {
        var entry = service.stop();
        System.out.println("Учёт остановлен. Длительность: " + format(entry.durationSeconds(entry.getEndedAt())));
    }

    private void showReport(ReportFactory factory) {
        System.out.print("Дата (ГГГГ-ММ-ДД), Enter — сегодня: ");
        String value = scanner.nextLine().trim();
        LocalDate date;
        try { date = value.isEmpty() ? LocalDate.now() : LocalDate.parse(value); }
        catch (DateTimeParseException exception) { throw new IllegalArgumentException("Введите дату в формате ГГГГ-ММ-ДД."); }
        System.out.println(service.report(date, factory.createStrategy()));
    }

    private long readLong() {
        try { return Long.parseLong(scanner.nextLine().trim()); }
        catch (NumberFormatException exception) { throw new IllegalArgumentException("Введите номер задачи цифрами."); }
    }

    private String format(long seconds) {
        return String.format("%02d:%02d:%02d", seconds / 3600, (seconds % 3600) / 60, seconds % 60);
    }
}
