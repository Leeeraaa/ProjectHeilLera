package io.github.leeeraaa.airbooking;

import java.io.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import static java.nio.charset.StandardCharsets.UTF_8;

class Checks {
    final LocalDate day = LocalDate.of(2026,12,15);
    final BigDecimal one = BigDecimal.ONE;
    final Flight f = flight("HL101",5400), g = flight("HL205",5000), h = flight("HL302",5400);
    final String row = "HL101,Москва,Казань,2026-12-15,5400";
    final BookingService service = new BookingService();

    Flight flight(String id, int price) {
        return new Flight(id,"Москва","Казань",day,BigDecimal.valueOf(price));
    }

    List<Flight> sort(String order, Flight... flights) {
        FlightCatalog stub = (a,b,d) -> List.of(flights);
        return new FlightSearch(stub).find("Москва","Казань",day,order);
    }

    void eq(Object expected, Object actual) {
        if (!Objects.equals(expected,actual))
            throw new AssertionError("Expected " + expected + ", got " + actual);
    }

    void bad(Runnable action) {
        try { action.run(); } catch (IllegalArgumentException expected) { return; }
        throw new AssertionError("Expected IllegalArgumentException");
    }

    void duplicate(BookingService service, Flight flight) {
        try { service.reserve(flight,"12A"); } catch (IllegalStateException expected) { return; }
        throw new AssertionError("Duplicate reservation accepted");
    }

    String run(String... command) throws IOException {
        var old = System.out;
        var bytes = new ByteArrayOutputStream();
        try (var out = new PrintStream(bytes,true,UTF_8)) {
            System.setOut(out);
            Main.main(command.length == 0 ? command : command[0].split(" "));
        } finally { System.setOut(old); }
        return bytes.toString(UTF_8).replace("\r","").strip();
    }
}
