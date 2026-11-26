package io.github.leeeraaa.airbooking.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Flight(String number, String origin, String destination,
                     LocalDate date, BigDecimal price) { }
