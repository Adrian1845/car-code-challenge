package com.challenge.car.infrastructure.adapter.output.messaging;

import com.challenge.car.domain.model.Search;
import com.challenge.car.domain.model.SearchId;
import com.challenge.car.domain.port.output.SearchEventPort;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducer implements SearchEventPort {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishSearchEvent(SearchId id, Search search) {
        this.kafkaTemplate.send("car_availability_searches", id.value(), search);
    }
}