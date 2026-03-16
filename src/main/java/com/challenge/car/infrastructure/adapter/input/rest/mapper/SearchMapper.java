package com.challenge.car.infrastructure.adapter.input.rest.mapper;

import com.challenge.car.domain.model.Search;
import com.challenge.car.infrastructure.adapter.input.rest.dto.SearchRequestDTO;

public class SearchMapper {
    public static Search toDomain(SearchRequestDTO dto) {
        return new Search(
                dto.carId(),
                dto.checkIn(),
                dto.checkOut(),
                dto.ages()
        );
    }
    public static SearchRequestDTO toDto(Search search) {
        return new SearchRequestDTO(
                search.carId(),
                search.checkIn(),
                search.checkOut(),
                search.ages()
        );
    }
}