package com.challenge.car.domain.port.output;

import com.challenge.car.domain.model.Search;
import com.challenge.car.domain.model.SearchId;

public interface SearchEventPort {
    void publishSearchEvent(SearchId id, Search search);
}