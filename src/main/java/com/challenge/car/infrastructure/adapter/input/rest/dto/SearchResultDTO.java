package com.challenge.car.infrastructure.adapter.input.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record SearchResultDTO(
        @Schema(example = "d4f90616-6c30-4662-8bc2-3224d7cee9cb")
        String searchId,
        SearchRequestDTO search,
        long count
) {}
