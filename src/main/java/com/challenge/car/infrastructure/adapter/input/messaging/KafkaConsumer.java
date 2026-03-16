package com.challenge.car.infrastructure.adapter.input.messaging;

import com.challenge.car.domain.model.Search;
import com.challenge.car.infrastructure.adapter.output.persistence.SearchEntity;
import com.challenge.car.infrastructure.adapter.output.persistence.JpaSearchRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    private final JpaSearchRepository repository;

    public KafkaConsumer(JpaSearchRepository repository) {
        this.repository = repository;
    }

    @KafkaListener(
            topics = "car_availability_searches",
            groupId = "car-search-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(Search search, @Header(KafkaHeaders.RECEIVED_KEY) String searchId) {
        SearchEntity entity = new SearchEntity(
                searchId,
                search.carId(),
                search.checkIn(),
                search.checkOut(),
                search.ages()
        );
        repository.save(entity);
    }
}