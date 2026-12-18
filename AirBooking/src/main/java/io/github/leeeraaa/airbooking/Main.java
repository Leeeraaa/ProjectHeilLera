package io.github.leeeraaa.airbooking;

import java.io.IOException;
import java.time.*;

public class Main {
    public static void main(String[] args) throws IOException {
        if (args.length == 0) args = new String[]{"Москва","Казань","2026-12-15","price","12A"};
        if (args.length != 5) {
            System.out.println("Укажите пять аргументов: откуда куда дата сортировка место");
            return;
        }
        try {
            var results = new FlightSearch(new CsvFlightCatalog())
                    .find(args[0], args[1], LocalDate.parse(args[2]), args[3]);
            if (results.isEmpty()) {
                System.out.println("Рейсы не найдены");
                return;
            }
            for (Flight f : results)
                System.out.println(f.number() + " " + f.price() + " RUB");
            var b = new BookingService().reserve(results.get(0), args[4]);
            System.out.println(b.pnr() + " " + b.flight().number() + " " + b.seat());
        } catch (DateTimeException e) {
            System.out.println("Неверная дата");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
