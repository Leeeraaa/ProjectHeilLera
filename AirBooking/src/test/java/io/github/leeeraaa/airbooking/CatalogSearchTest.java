package io.github.leeeraaa.airbooking;

import org.junit.jupiter.api.Test;
import java.util.List;

class CatalogSearchTest extends Checks {
    @Test
    void direct() throws Exception {
        eq(2,new CsvFlightCatalog().search("Москва","Казань",day.plusDays(0)).size());
    }

    @Test
    void reverse() throws Exception {
        eq(1,new CsvFlightCatalog().search("Казань","Москва",day.plusDays(1)).size());
    }

    @Test
    void wrongDay() throws Exception {
        eq(0,new CsvFlightCatalog().search("Москва","Казань",day.plusDays(2)).size());
    }

    @Test
    void unknown() throws Exception {
        eq(0,new CsvFlightCatalog().search("Омск","Казань",day.plusDays(0)).size());
    }

    @Test
    void spaces() throws Exception {
        eq(2,new CsvFlightCatalog().search(" Москва "," Казань ",day.plusDays(0)).size());
    }

    @Test
    void caseInsensitive() throws Exception {
        eq(2,new CsvFlightCatalog().search("москва","КАЗАНЬ",day.plusDays(0)).size());
    }

    @Test
    void sameCity() throws Exception {
        eq(0,new CsvFlightCatalog().search("Москва","Москва",day.plusDays(0)).size());
    }
}
