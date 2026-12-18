package io.github.leeeraaa.airbooking;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public record Flight(String number, String origin, String destination, LocalDate date, BigDecimal price) {
    public Flight {
        Objects.requireNonNull(date);
        if (!number.matches("[A-Z]{2}[0-9]{3}") || origin.isBlank() || destination.isBlank()
                || origin.equalsIgnoreCase(destination) || price.signum() <= 0)
            throw new IllegalArgumentException("Неверные данные рейса");
    }
}
