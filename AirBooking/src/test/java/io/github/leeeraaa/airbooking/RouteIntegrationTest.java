package io.github.leeeraaa.airbooking;

import org.junit.jupiter.api.Test;
import java.util.List;

class RouteIntegrationTest extends Checks {
    @Test
    void cheapest() throws Exception {
        eq("HL404 7500 RUB\nHL303 8300 RUB\nPNR1 HL404 3B",run("Москва Сочи 2026-12-15 price 3B"));
    }

    @Test
    void byNumber() throws Exception {
        eq("HL303 8300 RUB\nHL404 7500 RUB\nPNR1 HL303 3B",run("Москва Сочи 2026-12-15 number 3B"));
    }

    @Test
    void noFlight() throws Exception {
        eq("Рейсы не найдены",run("Москва Казань 2026-12-17 price 3B"));
    }
}
