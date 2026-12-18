package io.github.leeeraaa.airbooking;

import org.junit.jupiter.api.Test;
import java.util.List;

class FlightTest extends Checks {
    @Test
    void valid() throws Exception {
        eq(5400, f.price().intValue());
    }

    @Test
    void number() throws Exception {
        bad(() -> flight("1", 5));
    }

    @Test
    void negative() throws Exception {
        bad(() -> flight("HL101", -1));
    }

    @Test
    void zero() throws Exception {
        bad(() -> flight("HL101", 0));
    }

    @Test
    void sameCity() throws Exception {
        bad(() -> new Flight("HL101","А","а",day,one));
    }

    @Test
    void emptyOrigin() throws Exception {
        bad(() -> new Flight("HL101","","Б",day,one));
    }

    @Test
    void emptyDestination() throws Exception {
        bad(() -> new Flight("HL101","А","",day,one));
    }
}
