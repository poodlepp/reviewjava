package com.example.reviewjava;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class ReviewjavaModularityTest {

    @Test
    void verifiesModuleBoundaries() {
        ApplicationModules.of(ReviewjavaApplication.class).verify();
    }
}
