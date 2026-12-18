package io.github.leeeraaa.airbooking;

public record Booking(Flight flight, String seat, String pnr) {
    public Booking {
        if (flight == null || !seat.matches("([1-9]|[12][0-9]|30)[A-F]") || pnr.isBlank())
            throw new IllegalArgumentException("Проверьте бронь и место (1A–30F)");
    }
}
