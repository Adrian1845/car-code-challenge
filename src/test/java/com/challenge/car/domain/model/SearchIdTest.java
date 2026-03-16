package com.challenge.car.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SearchIdTest {

    private static final String VALID_ID = "test-uuid";

    @Test
    void testSearchIdModel() {
        SearchId searchId = new SearchId(VALID_ID);
        SearchId generated = SearchId.generate();

        assertAll("Valid cases",
                () -> assertEquals(VALID_ID, searchId.value()),
                () -> assertNotNull(generated.value()),
                () -> assertFalse(generated.value().isBlank())
        );

        assertAll("Invalid cases",
                () -> assertThrows(IllegalArgumentException.class, () -> new SearchId(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> new SearchId("")),
                () -> assertThrows(IllegalArgumentException.class, () -> new SearchId("   "))
        );
    }
}