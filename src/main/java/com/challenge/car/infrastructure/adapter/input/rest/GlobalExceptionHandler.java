package com.challenge.car.infrastructure.adapter.input.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleJsonErrors(HttpMessageNotReadableException ex) {
        String fullMessage = ex.getMostSpecificCause().getMessage();

        String cleanMessage = fullMessage.contains("problem:")
                ? fullMessage.split("problem:")[1].trim()
                : fullMessage;

        return ResponseEntity.badRequest().body(Map.of(
                "error", "Invalid Request",
                "message", cleanMessage
        ));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleDomainErrors(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(Map.of(
                "error", "Business Rule Violation",
                "message", ex.getMessage()
        ));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) {
        String details = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> String.format("%s: %s", error.getField(), error.getDefaultMessage()))
                .collect(Collectors.joining(", "));

        return ResponseEntity.badRequest().body(Map.of(
                "error", "Validation Failed",
                "message", details,
                "status", 400
        ));
    }
}