package com.designpatterns.microservices.datamanagement.saga;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

/** The demo checks every scenario itself and throws on the first broken one, so running it is the test. */
class SagaDemoTest {

    @Test
    void allScenariosPass() {
        assertDoesNotThrow(() -> SagaDemo.main(new String[0]));
    }
}
