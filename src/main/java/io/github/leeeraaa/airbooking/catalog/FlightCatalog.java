package io.github.leeeraaa.airbooking.catalog;

import io.github.leeeraaa.airbooking.model.Flight;
import java.time.LocalDate;
import java.util.List;

public interface FlightCatalog {
    List<Flight> search(String origin, String destination, LocalDate date);
}
