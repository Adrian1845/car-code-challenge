package com.challenge.car.domain.model;

import java.util.UUID;

public record SearchId(String value) {
    public SearchId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Search ID cannot be empty");
        }
    }

    public static SearchId generate() {
        return new SearchId(UUID.randomUUID().toString());
    }
}