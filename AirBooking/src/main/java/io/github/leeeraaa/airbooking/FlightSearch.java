package io.github.leeeraaa.airbooking;

import java.time.LocalDate;
import java.util.*;

public class FlightSearch {
    private final FlightCatalog catalog;

    public FlightSearch(FlightCatalog catalog) {
        this.catalog = catalog;
    }

    public List<Flight> find(String from, String to, LocalDate date, String order) {
        Comparator<Flight> ranking = switch (order) {
            case "price" -> Comparator.comparing(Flight::price).thenComparing(Flight::number);
            case "number" -> Comparator.comparing(Flight::number);
            default -> throw new IllegalArgumentException("Сортировка: price или number");
        };
        return catalog.search(from, to, date).stream().sorted(ranking).toList();
    }
}
