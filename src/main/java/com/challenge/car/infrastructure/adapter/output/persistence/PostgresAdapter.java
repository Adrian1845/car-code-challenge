package com.challenge.car.infrastructure.adapter.output.persistence;

import com.challenge.car.domain.model.Search;
import com.challenge.car.domain.model.SearchId;
import com.challenge.car.domain.port.output.SearchRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class PostgresAdapter implements SearchRepository {

    private final JpaSearchRepository jpaRepository;

    public PostgresAdapter(JpaSearchRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Search> findById(SearchId id) {
        return jpaRepository.findBySearchId(id.value())
                .map(entity -> new Search(
                        entity.getcarId(),
                        entity.getCheckIn(),
                        entity.getCheckOut(),
                        entity.getAges()
                ));
    }

    @Override
    public long getSimilarSearchesCount(Search search) {
        List<Integer> agesList = new ArrayList<>(search.ages());
        Integer[] agesArray = agesList.toArray(new Integer[0]);

        return jpaRepository.countSimilarSearches(
                search.carId(),
                search.checkIn(),
                search.checkOut(),
                agesArray
        );
    }
}