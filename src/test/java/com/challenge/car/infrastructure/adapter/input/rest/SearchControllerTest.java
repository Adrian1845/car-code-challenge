package com.challenge.car.infrastructure.adapter.input.rest;

import com.challenge.car.domain.model.Search;
import com.challenge.car.domain.model.SearchId;
import com.challenge.car.domain.port.input.SearchResult;
import com.challenge.car.domain.port.input.SearchUseCase;
import com.challenge.car.infrastructure.adapter.input.messaging.KafkaConsumer;
import com.challenge.car.infrastructure.adapter.input.rest.dto.SearchRequestDTO;
import com.challenge.car.infrastructure.adapter.output.persistence.JpaSearchRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SearchController.class)
@AutoConfigureMockMvc
class SearchControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private SearchUseCase searchUseCase;

    @MockitoBean
    private JpaSearchRepository jpaSearchRepository;

    @MockitoBean
    private KafkaConsumer kafkaConsumer;

    private static final String SEARCH_ID = "uuid-123";

    @Test
    void testSearchEndpoint() throws Exception {
        SearchRequestDTO request = new SearchRequestDTO(
                "H1",
                LocalDate.of(2023, 12, 29),
                LocalDate.of(2023, 12, 31),
                List.of(30, 5)
        );

        when(searchUseCase.execute(any(Search.class))).thenReturn(new SearchId("uuid-123"));

        mockMvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.searchId").value("uuid-123"));
    }

    @Test
    void testSearchValidationFailure() throws Exception {
        mockMvc.perform(post("/search")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Failed"));
    }

    @Test
    void testGetCountEndpoints() throws Exception {
        Search domainSearch = new Search("H1", LocalDate.now(), LocalDate.now().plusDays(1), List.of(30));
        SearchResult result = new SearchResult(SEARCH_ID, domainSearch, 10L);

        when(searchUseCase.getCount(new SearchId(SEARCH_ID))).thenReturn(Optional.of(result));
        when(searchUseCase.getCount(new SearchId("not-found"))).thenReturn(Optional.empty());

        mockMvc.perform(get("/search/count").param("searchId", SEARCH_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.searchId").value(SEARCH_ID))
                .andExpect(jsonPath("$.count").value(10));

        mockMvc.perform(get("/search/count").param("searchId", "not-found"))
                .andExpect(status().isNotFound());
    }
}