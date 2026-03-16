package com.challenge.car.domain.service;

import com.challenge.car.domain.model.Search;
import com.challenge.car.domain.model.SearchId;
import com.challenge.car.domain.port.input.SearchResult;
import com.challenge.car.domain.port.output.SearchEventPort;
import com.challenge.car.domain.port.output.SearchRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class SearchServiceTest {

    private SearchEventPort eventPort;
    private SearchRepository repository;
    private SearchService searchService;

    private static final SearchId VALID_ID = new SearchId("uuid-123");
    private static final Search SEARCH = new Search("H1", LocalDate.now(), LocalDate.now().plusDays(1), List.of(30));
    private static final long SIMILAR_COUNT = 5L;

    @BeforeEach
    void setUp() {
        eventPort = mock(SearchEventPort.class);
        repository = mock(SearchRepository.class);
        searchService = new SearchService(eventPort, repository);
    }

    @Test
    void testSearchServiceFlows() {
        when(repository.findById(VALID_ID)).thenReturn(Optional.of(SEARCH));
        when(repository.getSimilarSearchesCount(SEARCH)).thenReturn(SIMILAR_COUNT);
        when(repository.findById(new SearchId("not-found"))).thenReturn(Optional.empty());

        SearchId generatedId = searchService.execute(SEARCH);
        Optional<SearchResult> foundResult = searchService.getCount(VALID_ID);
        Optional<SearchResult> emptyResult = searchService.getCount(new SearchId("not-found"));

        assertAll("Execution and Verification",
                () -> assertNotNull(generatedId.value()),
                () -> verify(eventPort, times(1)).publishSearchEvent(any(SearchId.class), eq(SEARCH)),
                () -> {
                    assertTrue(foundResult.isPresent());
                    SearchResult res = foundResult.get();
                    assertEquals(VALID_ID.value(), res.searchId());
                    assertEquals(SIMILAR_COUNT, res.count());
                },
                () -> assertFalse(emptyResult.isPresent())
        );

        verify(repository, times(1)).getSimilarSearchesCount(SEARCH);
    }
}