package io.github.leeeraaa.airbooking;

import java.util.*;

public class BookingService {
    private final Map<String, Booking> reservations = new HashMap<>();

    public synchronized Booking reserve(Flight flight, String seat) {
        String key = flight.number() + "/" + flight.date() + "/" + seat;
        if (reservations.containsKey(key))
            throw new IllegalStateException("Место уже занято");
        Booking booking = new Booking(flight, seat, "PNR" + (reservations.size() + 1));
        reservations.put(key, booking);
        return booking;
    }
}
