package com.challenge.car.infrastructure.adapter.output.persistence;

import com.challenge.car.domain.model.Search;
import com.challenge.car.domain.model.SearchId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


class PostgresAdapterTest {

    private JpaSearchRepository jpaRepository;
    private PostgresAdapter postgresAdapter;

    private static final String SEARCH_ID = "test-uuid";
    private static final Search SEARCH = new Search(
            "car1",
            LocalDate.now(),
            LocalDate.now().plusDays(2),
            List.of(30, 5)
    );

    @BeforeEach
    void setUp() {
        jpaRepository = mock(JpaSearchRepository.class);
        postgresAdapter = new PostgresAdapter(jpaRepository);
    }

    @Test
    void testFindById_Found() {
        SearchEntity entity = new SearchEntity(
                SEARCH_ID,
                SEARCH.carId(),
                SEARCH.checkIn(),
                SEARCH.checkOut(),
                SEARCH.ages()
        );
        when(jpaRepository.findBySearchId(SEARCH_ID)).thenReturn(Optional.of(entity));

        Optional<Search> result = postgresAdapter.findById(new SearchId(SEARCH_ID));

        assertTrue(result.isPresent());
        assertEquals(SEARCH.carId(), result.get().carId());
        verify(jpaRepository).findBySearchId(SEARCH_ID);
    }

    @Test
    void testGetSimilarSearchesCount() {
        when(jpaRepository.countSimilarSearches(
                eq(SEARCH.carId()),
                eq(SEARCH.checkIn()),
                eq(SEARCH.checkOut()),
                any(Integer[].class)
        )).thenReturn(15L);

        long count = postgresAdapter.getSimilarSearchesCount(SEARCH);

        assertEquals(15L, count);
        verify(jpaRepository).countSimilarSearches(
                eq(SEARCH.carId()),
                eq(SEARCH.checkIn()),
                eq(SEARCH.checkOut()),
                argThat(array -> array.length == 2 && array[0] == 30 && array[1] == 5)
        );
    }
}