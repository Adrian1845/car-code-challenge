package com.challenge.car.domain.port.input;

import com.challenge.car.domain.model.Search;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class SearchResultTest {

    private static final String SEARCH_ID = "uuid-123";
    private static final long COUNT = 100L;
    private static final Search SEARCH = new Search(
            "H1",
            LocalDate.now(),
            LocalDate.now().plusDays(1),
            List.of(30, 25)
    );

    @Test
    void testSearchResultModel() {
        SearchResult result = new SearchResult(SEARCH_ID, SEARCH, COUNT);

        assertAll("State Integrity",
                () -> assertEquals(SEARCH_ID, result.searchId()),
                () -> assertEquals(SEARCH, result.search()),
                () -> assertEquals(COUNT, result.count())
        );

        assertAll("Equality and Hash",
                () -> {
                    SearchResult identical = new SearchResult(SEARCH_ID, SEARCH, COUNT);
                    assertEquals(result, identical);
                    assertEquals(result.hashCode(), identical.hashCode());
                },
                () -> assertNotEquals(new SearchResult("other", SEARCH, COUNT), result)
        );
    }
}