package io.github.leeeraaa.airbooking;

import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest extends Checks {
    @Test
    void defaults() throws Exception {
        eq("HL101 5400 RUB\nHL205 6200 RUB\nPNR1 HL101 12A",run());
    }

    @Test
    void usage() throws Exception {
        eq(true,run("Москва").contains("пять"));
    }

    @Test
    void date() throws Exception {
        eq("Неверная дата",run("Москва Казань 2026-02-30 price 1A"));
    }

    @Test
    void unknown() throws Exception {
        eq("Рейсы не найдены",run("Омск Казань 2026-12-15 price 1A"));
    }

    @Test
    void order() throws Exception {
        eq(true,run("Москва Казань 2026-12-15 time 1A").contains("Сортировка"));
    }

    @Test
    void seat() throws Exception {
        eq(true,run("Москва Казань 2026-12-15 price 31A").contains("Проверьте"));
    }

    @Test
    void reverse() throws Exception {
        eq("HL302 5800 RUB\nPNR1 HL302 2F",run("Казань Москва 2026-12-16 number 2F"));
    }
}
