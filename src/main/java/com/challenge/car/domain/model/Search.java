package com.challenge.car.domain.model;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public record Search(
        String carId,
        LocalDate checkIn,
        LocalDate checkOut,
        List<Integer> ages
) {
    public Search {
        Objects.requireNonNull(carId);
        Objects.requireNonNull(checkIn);
        Objects.requireNonNull(checkOut);
        Objects.requireNonNull(ages);

        if (!checkIn.isBefore(checkOut)) {
            throw new IllegalArgumentException("Check-in date must be before check-out date");
        }
        ages = List.copyOf(ages);
    }
}