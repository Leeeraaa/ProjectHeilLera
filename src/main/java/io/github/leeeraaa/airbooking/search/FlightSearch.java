package io.github.leeeraaa.airbooking.search;

import io.github.leeeraaa.airbooking.catalog.FlightCatalog;
import io.github.leeeraaa.airbooking.model.Flight;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public final class FlightSearch {
    private final FlightCatalog catalog;
    private final Comparator<Flight> ranking;

    public FlightSearch(FlightCatalog catalog, Comparator<Flight> ranking) {
        this.catalog = Objects.requireNonNull(catalog);
        this.ranking = Objects.requireNonNull(ranking);
    }

    public List<Flight> find(String origin, String destination, LocalDate date) {
        return catalog.search(origin, destination, date).stream().sorted(ranking).toList();
    }
}
