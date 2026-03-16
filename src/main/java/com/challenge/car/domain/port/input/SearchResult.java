package com.challenge.car.domain.port.input;

import com.challenge.car.domain.model.Search;

public record SearchResult(String searchId, Search search, long count) {}