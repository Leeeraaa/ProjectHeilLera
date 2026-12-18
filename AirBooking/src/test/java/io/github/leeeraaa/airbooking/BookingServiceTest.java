package io.github.leeeraaa.airbooking;

import org.junit.jupiter.api.Test;
import java.util.List;

class BookingServiceTest extends Checks {
    @Test
    void first() throws Exception {
        eq("PNR1",service.reserve(f,"12A").pnr());
    }

    @Test
    void duplicate() throws Exception {
        service.reserve(f,"12A"); duplicate(service,f);
    }

    @Test
    void anotherSeat() throws Exception {
        service.reserve(f,"12A"); eq("PNR2",service.reserve(f,"12B").pnr());
    }

    @Test
    void anotherDay() throws Exception {
        service.reserve(f,"12A"); eq("12A",service.reserve(new Flight(f.number(),"Москва","Казань",day.plusDays(1),one),"12A").seat());
    }

    @Test
    void anotherNumber() throws Exception {
        service.reserve(f,"12A"); eq(g,service.reserve(g,"12A").flight());
    }

    @Test
    void invalid() throws Exception {
        bad(() -> service.reserve(f,"0A"));
    }

    @Test
    void afterFailure() throws Exception {
        bad(() -> service.reserve(f,"12G")); eq("PNR1",service.reserve(f,"12A").pnr());
    }
}
