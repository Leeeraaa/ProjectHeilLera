package io.github.leeeraaa.airbooking;

import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

public class CsvFlightCatalog implements FlightCatalog {
    private final List<Flight> flights;

    public CsvFlightCatalog() throws IOException {
        try (var input = CsvFlightCatalog.class.getResourceAsStream("/flights.csv")) {
            if (input == null) throw new FileNotFoundException("flights.csv");
            try (var reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
                flights = reader.lines().map(CsvFlightCatalog::parse).toList();
            }
        }
    }

    // Учебный файл без заголовка, кавычек и запятых внутри полей.
    static Flight parse(String line) {
        String[] f = line.split(",", -1);
        if (f.length != 5) throw new IllegalArgumentException("Ожидается пять полей");
        return new Flight(f[0], f[1], f[2], LocalDate.parse(f[3]), new BigDecimal(f[4]));
    }

    public List<Flight> search(String from, String to, LocalDate date) {
        return flights.stream().filter(f -> f.origin().equalsIgnoreCase(from.strip())
                && f.destination().equalsIgnoreCase(to.strip()) && f.date().equals(date)).toList();
    }
}
