package com.challenge.car.domain.service;

import com.challenge.car.domain.model.Search;
import com.challenge.car.domain.model.SearchId;
import com.challenge.car.domain.port.input.SearchUseCase;
import com.challenge.car.domain.port.input.SearchResult;
import com.challenge.car.domain.port.output.SearchEventPort;
import com.challenge.car.domain.port.output.SearchRepository;
import java.util.Optional;

public class SearchService implements SearchUseCase {

    private final SearchEventPort eventPort;
    private final SearchRepository repository;

    public SearchService(SearchEventPort eventPort, SearchRepository repository) {
        this.eventPort = eventPort;
        this.repository = repository;
    }

    @Override
    public SearchId execute(Search search) {
        SearchId id = SearchId.generate();
        eventPort.publishSearchEvent(id, search);
        return id;
    }

    @Override
    public Optional<SearchResult> getCount(SearchId id) {
        return repository.findById(id)
                .map(search -> new SearchResult(id.value(), search, repository.getSimilarSearchesCount(search)));
    }
}