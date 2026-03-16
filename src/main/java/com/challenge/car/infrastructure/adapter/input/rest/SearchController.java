package com.challenge.car.infrastructure.adapter.input.rest;

import com.challenge.car.domain.model.SearchId;
import com.challenge.car.domain.port.input.SearchUseCase;
import com.challenge.car.infrastructure.adapter.input.rest.dto.SearchRequestDTO;
import com.challenge.car.infrastructure.adapter.input.rest.dto.SearchResponseDTO;
import com.challenge.car.infrastructure.adapter.input.rest.dto.SearchResultDTO;
import com.challenge.car.infrastructure.adapter.input.rest.mapper.SearchMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/search")
public class SearchController {

    private final SearchUseCase searchUseCase;

    public SearchController(SearchUseCase searchUseCase) {
        this.searchUseCase = searchUseCase;
    }

    @Operation(summary = "Create a search request", description = "Sends search data to Kafka and returns a unique ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Search created successfully",
                    content = @Content(schema = @Schema(implementation = SearchResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data",
                    content = @Content)
    })
    @PostMapping
    public ResponseEntity<SearchResponseDTO> search(@Valid @RequestBody SearchRequestDTO request) {
        var searchDomain = SearchMapper.toDomain(request);
        var searchId = searchUseCase.execute(searchDomain);
        return ResponseEntity.ok(new SearchResponseDTO(searchId.value()));
    }

    @Operation(summary = "Get search count", description = "Returns the number of identical searches found in DB.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Search result found",
                    content = @Content(schema = @Schema(implementation = SearchResultDTO.class))),
            @ApiResponse(responseCode = "404", description = "Search ID not found",
                    content = @Content)
    })
    @GetMapping("/count")
    public ResponseEntity<SearchResultDTO> getCount(@RequestParam String searchId) {
        return searchUseCase.getCount(new SearchId(searchId))
                .map(domainResult -> new SearchResultDTO(
                        domainResult.searchId(),
                        SearchMapper.toDto(domainResult.search()),
                        domainResult.count()
                ))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}