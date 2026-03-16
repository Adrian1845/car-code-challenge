package com.challenge.car.infrastructure.adapter.input.rest;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void testHandleJsonErrorsWithProblem() {
        HttpMessageNotReadableException ex = mock(HttpMessageNotReadableException.class);
        Throwable cause = mock(Throwable.class);

        when(ex.getMostSpecificCause()).thenReturn(cause);
        when(cause.getMessage()).thenReturn("JSON parse error: Unexpected character; problem: Missing carId field");

        ResponseEntity<Map<String, String>> response = handler.handleJsonErrors(ex);

        assertAll("JSON Split Logic",
                () -> assertEquals(400, response.getStatusCode().value()),
                () -> assertEquals("Missing carId field", response.getBody().get("message")),
                () -> assertEquals("Invalid Request", response.getBody().get("error"))
        );
    }

    @Test
    void testHandleJsonErrorsWithoutProblem() {
        HttpMessageNotReadableException ex = mock(HttpMessageNotReadableException.class);
        Throwable cause = mock(Throwable.class);

        when(ex.getMostSpecificCause()).thenReturn(cause);
        when(cause.getMessage()).thenReturn("Generic JSON error");

        ResponseEntity<Map<String, String>> response = handler.handleJsonErrors(ex);

        assertEquals("Generic JSON error", response.getBody().get("message"));
    }

    @Test
    void testHandleIllegalArgumentException() {
        ResponseEntity<Map<String, String>> response =
                handler.handleDomainErrors(new IllegalArgumentException("Domain error"));

        assertAll("Domain Error Mapping",
                () -> assertEquals(400, response.getStatusCode().value()),
                () -> assertEquals("Business Rule Violation", response.getBody().get("error")),
                () -> assertEquals("Domain error", response.getBody().get("message"))
        );
    }
}