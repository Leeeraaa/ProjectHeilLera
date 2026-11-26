package io.github.leeeraaa.airbooking;

import io.github.leeeraaa.airbooking.booking.BookingService;
import io.github.leeeraaa.airbooking.catalog.CsvFlightCatalog;
import io.github.leeeraaa.airbooking.model.Flight;
import io.github.leeeraaa.airbooking.search.FlightSearch;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Comparator;

public final class Main {
    private Main() { }

    public static void main(String[] args) {
        var out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        var err = new PrintStream(System.err, true, StandardCharsets.UTF_8);
        if (args.length != 0 && args.length != 3 && args.length != 4) {
            err.println("Аргументы: город-вылета город-прилёта ГГГГ-ММ-ДД [price|number]");
            System.exit(2);
        }

        try {
            boolean demo = args.length == 0;
            String origin = demo ? "Москва" : args[0];
            String destination = demo ? "Казань" : args[1];
            LocalDate date = LocalDate.parse(demo ? "2026-12-15" : args[2]);
            String order = args.length == 4 ? args[3] : "price";
            Comparator<Flight> ranking = switch (order) {
                case "price" -> Comparator.comparing(Flight::price).thenComparing(Flight::number);
                case "number" -> Comparator.comparing(Flight::number);
                default -> throw new IllegalArgumentException("Порядок сортировки: price или number");
            };
            var search = new FlightSearch(new CsvFlightCatalog(), ranking);
            var flights = search.find(origin, destination, date);
            if (flights.isEmpty()) {
                out.println("Подходящих рейсов нет.");
                return;
            }
            for (Flight flight : flights) {
                out.printf("%s %s → %s %s %s RUB%n", flight.number(), flight.origin(),
                        flight.destination(), flight.date(), flight.price().toPlainString());
            }
            if (demo) {
                var booking = new BookingService().reserve(flights.get(0), "12A", "demo@example.org");
                out.printf("Бронь %s, рейс %s, место %s%n",
                        booking.pnr(), booking.flight().number(), booking.seat());
            }
        } catch (DateTimeParseException exception) {
            err.println("Введите дату в формате ГГГГ-ММ-ДД.");
            System.exit(2);
        } catch (IllegalArgumentException exception) {
            err.println(exception.getMessage());
            System.exit(2);
        } catch (IOException exception) {
            err.println("Не удалось прочитать каталог рейсов: " + exception.getMessage());
            System.exit(1);
        }
    }
}
