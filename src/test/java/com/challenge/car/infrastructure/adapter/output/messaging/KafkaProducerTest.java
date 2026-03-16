package com.challenge.car.infrastructure.adapter.output.messaging;

import com.challenge.car.domain.model.Search;
import com.challenge.car.domain.model.SearchId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.kafka.core.KafkaTemplate;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

class KafkaProducerTest {

    private KafkaTemplate<String, Object> kafkaTemplate;
    private KafkaProducer kafkaProducer;

    private static final SearchId ID = new SearchId("uuid-123");
    private static final Search SEARCH = new Search("H1", LocalDate.now(), LocalDate.now().plusDays(1), List.of(30));
    private static final String TOPIC = "car_availability_searches";

    @BeforeEach
    @SuppressWarnings("unchecked")
    void setUp() {
        kafkaTemplate = mock(KafkaTemplate.class);
        kafkaProducer = new KafkaProducer(kafkaTemplate);
    }

    @Test
    void testPublishSearchEvent() {
        kafkaProducer.publishSearchEvent(ID, SEARCH);

        assertAll("Kafka Interaction",
                () -> verify(kafkaTemplate, times(1)).send(eq(TOPIC), eq(ID.value()), eq(SEARCH)),
                () -> verifyNoMoreInteractions(kafkaTemplate)
        );
    }
}