package com.challenge.car.domain.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SearchTest {

    private static final String car_ID = "H1";
    private static final LocalDate CHECK_IN = LocalDate.now().plusDays(1);
    private static final LocalDate CHECK_OUT = LocalDate.now().plusDays(2);
    private static final List<Integer> AGES = List.of(30, 5);

    @Test
    void testSearchModel() {
        Search search = new Search(car_ID, CHECK_IN, CHECK_OUT, AGES);

        assertAll("Happy Path and Immutability",
                () -> assertEquals(car_ID, search.carId()),
                () -> assertEquals(CHECK_IN, search.checkIn()),
                () -> assertEquals(CHECK_OUT, search.checkOut()),
                () -> assertEquals(AGES, search.ages()),
                () -> assertThrows(UnsupportedOperationException.class, () -> search.ages().add(10))
        );

        assertAll("Exceptions",
                () -> assertThrows(IllegalArgumentException.class, () -> new Search(car_ID, CHECK_OUT, CHECK_IN, AGES)),
                () -> assertThrows(NullPointerException.class, () -> new Search(null, CHECK_IN, CHECK_OUT, AGES)),
                () -> assertThrows(NullPointerException.class, () -> new Search(car_ID, null, CHECK_OUT, AGES))
        );
    }
}