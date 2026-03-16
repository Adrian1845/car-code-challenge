package com.challenge.car;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@SpringBootTest
@ActiveProfiles("test")
class CarApplicationTest {

    @Test
    void contextLoads() {
        assertAll("Application Startup",
                () -> assertDoesNotThrow(() -> CarApplication.main(new String[]{}))
        );
    }
}