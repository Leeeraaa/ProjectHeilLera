package io.github.leeeraaa.airbooking.catalog;

import io.github.leeeraaa.airbooking.model.Flight;
import org.apache.commons.csv.CSVFormat;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class CsvFlightCatalog implements FlightCatalog {
    private final List<Flight> flights;

    public CsvFlightCatalog() throws IOException {
        var stream = Objects.requireNonNull(
                CsvFlightCatalog.class.getResourceAsStream("/flights.csv"), "flights.csv");
        var format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();
        var loaded = new ArrayList<Flight>();
        try (var reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
             var parser = format.parse(reader)) {
            for (var row : parser) {
                loaded.add(new Flight(row.get("number"), row.get("origin"), row.get("destination"),
                        LocalDate.parse(row.get("date")), new BigDecimal(row.get("price"))));
            }
        }
        flights = List.copyOf(loaded);
    }

    @Override
    public List<Flight> search(String origin, String destination, LocalDate date) {
        return flights.stream()
                .filter(flight -> flight.origin().equalsIgnoreCase(origin)
                        && flight.destination().equalsIgnoreCase(destination)
                        && flight.date().equals(date))
                .toList();
    }
}
