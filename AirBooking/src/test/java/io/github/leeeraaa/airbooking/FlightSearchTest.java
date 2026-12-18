package io.github.leeeraaa.airbooking;

import org.junit.jupiter.api.Test;
import java.util.List;

class FlightSearchTest extends Checks {
    @Test
    void price() throws Exception {
        eq(List.of(g,f),sort("price",f,g));
    }

    @Test
    void number() throws Exception {
        eq(List.of(f,g),sort("number",g,f));
    }

    @Test
    void tie() throws Exception {
        eq(List.of(f,h),sort("price",h,f));
    }

    @Test
    void none() throws Exception {
        eq(List.of(),sort("price"));
    }

    @Test
    void single() throws Exception {
        eq(List.of(f),sort("number",f));
    }

    @Test
    void invalid() throws Exception {
        bad(() -> sort("time",f));
    }

    @Test
    void three() throws Exception {
        eq(List.of(g,f,h),sort("price",h,f,g));
    }
}
