package com.challenge.car.domain.port.input;

import com.challenge.car.domain.model.Search;
import com.challenge.car.domain.model.SearchId;
import java.util.Optional;

public interface SearchUseCase {
    SearchId execute(Search search);
    Optional<SearchResult> getCount(SearchId id);
}