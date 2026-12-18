package io.github.leeeraaa.airbooking;

import org.junit.jupiter.api.Test;
import java.util.List;

class ReservationIntegrationTest extends Checks {
    @Test
    void repeatReservation() throws Exception {
        var search = new FlightSearch(new CsvFlightCatalog());
        var first = search.find("Москва","Казань",day,"price").get(0);
        service.reserve(first,"12A");
        duplicate(service,search.find("Москва","Казань",day,"number").get(0));
    }

    @Test
    void nextDay() throws Exception {
        var search = new FlightSearch(new CsvFlightCatalog());
        service.reserve(search.find("Москва","Казань",day,"price").get(0),"12A");
        var next = search.find("Москва","Казань",day.plusDays(1),"price").get(0);
        eq("PNR2",service.reserve(next,"12A").pnr());
    }
}
