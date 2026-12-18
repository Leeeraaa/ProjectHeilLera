package io.github.leeeraaa.airbooking;

import java.time.LocalDate;
import java.util.List;

public interface FlightCatalog {
    List<Flight> search(String from, String to, LocalDate date);
}
