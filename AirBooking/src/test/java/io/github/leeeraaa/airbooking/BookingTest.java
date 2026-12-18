package io.github.leeeraaa.airbooking;

import org.junit.jupiter.api.Test;
import java.util.List;

class BookingTest extends Checks {
    @Test
    void first() throws Exception {
        eq("1A", new Booking(f,"1A","X").seat());
    }

    @Test
    void last() throws Exception {
        eq(f,new Booking(f,"30F","X").flight());
    }

    @Test
    void emptyCode() throws Exception {
        bad(() -> new Booking(f,"12A"," "));
    }

    @Test
    void missingFlight() throws Exception {
        bad(() -> new Booking(null,"12A","X"));
    }

    @Test
    void rowZero() throws Exception {
        bad(() -> new Booking(f,"0A","X"));
    }

    @Test
    void rowHigh() throws Exception {
        bad(() -> new Booking(f,"31B","X"));
    }

    @Test
    void letter() throws Exception {
        bad(() -> new Booking(f,"2G","X"));
    }
}
