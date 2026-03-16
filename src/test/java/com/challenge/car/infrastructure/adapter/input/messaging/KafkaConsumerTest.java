package com.challenge.car.infrastructure.adapter.input.messaging;

import com.challenge.car.domain.model.Search;
import com.challenge.car.infrastructure.adapter.output.persistence.JpaSearchRepository;
import com.challenge.car.infrastructure.adapter.output.persistence.SearchEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;


class KafkaConsumerTest {

    private JpaSearchRepository repository;
    private KafkaConsumer kafkaConsumer;

    private static final String SEARCH_ID = "uuid-test-123";
    private static final Search SEARCH = new Search(
            "car1",
            LocalDate.now(),
            LocalDate.now().plusDays(2),
            List.of(30, 5)
    );

    @BeforeEach
    void setUp() {
        repository = mock(JpaSearchRepository.class);
        kafkaConsumer = new KafkaConsumer(repository);
    }

    @Test
    void testConsumeAndSave() {
        ArgumentCaptor<SearchEntity> entityCaptor = ArgumentCaptor.forClass(SearchEntity.class);

        kafkaConsumer.consume(SEARCH, SEARCH_ID);

        verify(repository, times(1)).save(entityCaptor.capture());
        SearchEntity savedEntity = entityCaptor.getValue();

        assertAll("Entity Mapping Integrity",
                () -> assertEquals(SEARCH_ID, savedEntity.getSearchId()),
                () -> assertEquals(SEARCH.carId(), savedEntity.getcarId()),
                () -> assertEquals(SEARCH.checkIn(), savedEntity.getCheckIn()),
                () -> assertEquals(SEARCH.checkOut(), savedEntity.getCheckOut()),
                () -> assertEquals(SEARCH.ages(), savedEntity.getAges())
        );
    }
}