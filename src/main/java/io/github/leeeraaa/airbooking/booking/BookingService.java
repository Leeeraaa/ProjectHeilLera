package io.github.leeeraaa.airbooking.booking;

import io.github.leeeraaa.airbooking.model.Booking;
import io.github.leeeraaa.airbooking.model.Flight;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public final class BookingService {
    private record SeatKey(String flightNumber, java.time.LocalDate date, String seat) { }

    private final Map<SeatKey, Booking> reservations = new HashMap<>();

    public synchronized Booking reserve(Flight flight, String seat, String email) {
        Objects.requireNonNull(flight);
        if (seat == null || !seat.matches("(?:[1-9]|[12][0-9]|30)[A-F]")) {
            throw new IllegalArgumentException("Некорректное место (ряды 1–30, буквы A–F)");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Укажите электронную почту");
        }
        var key = new SeatKey(flight.number(), flight.date(), seat);
        if (reservations.containsKey(key)) {
            throw new IllegalStateException("Место уже забронировано");
        }
        var booking = new Booking(UUID.randomUUID().toString(), flight, seat, email);
        reservations.put(key, booking);
        return booking;
    }
}
