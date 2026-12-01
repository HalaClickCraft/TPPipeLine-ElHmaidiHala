package com.emsi.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests unitaires JUnit 5 pour la classe App.
 */
class AppTest {

    private final App app = new App();

    @Test
    void testGreeting() {
        assertEquals("Hello DevOps & Jenkins Pipeline!", app.getGreeting());
    }

    @Test
    void testAdd() {
        assertEquals(5, app.add(2, 3));
    }

    @Test
    void testMultiply() {
        assertEquals(20, app.multiply(4, 5));
    }
}
