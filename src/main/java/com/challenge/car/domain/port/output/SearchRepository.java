package com.challenge.car.domain.port.output;

import com.challenge.car.domain.model.Search;
import com.challenge.car.domain.model.SearchId;
import java.util.Optional;

public interface SearchRepository {
    Optional<Search> findById(SearchId id);
    long getSimilarSearchesCount(Search search);
}