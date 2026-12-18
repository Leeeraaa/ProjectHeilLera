package io.github.leeeraaa.airbooking;

import org.junit.jupiter.api.Test;
import java.util.List;

class CatalogParseTest extends Checks {
    @Test
    void valid() throws Exception {
        eq(f,CsvFlightCatalog.parse(row));
    }

    @Test
    void fraction() throws Exception {
        eq("5400.50",CsvFlightCatalog.parse(row+".50").price().toString());
    }

    @Test
    void missing() throws Exception {
        bad(() -> CsvFlightCatalog.parse("HL101,Москва"));
    }

    @Test
    void extra() throws Exception {
        bad(() -> CsvFlightCatalog.parse(row+",a"));
    }

    @Test
    void amount() throws Exception {
        bad(() -> CsvFlightCatalog.parse(row+"x"));
    }

    @Test
    void date() throws Exception {
        try { CsvFlightCatalog.parse(row.replace("12-15","02-30")); throw new AssertionError(); } catch (java.time.format.DateTimeParseException expected) {}
    }

    @Test
    void blank() throws Exception {
        bad(() -> CsvFlightCatalog.parse(""));
    }
}
