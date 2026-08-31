package com.devops;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    public void testMessage() {
        assertEquals(
            "Hello from Jenkins Maven Pipeline!",
            App.message()
        );
    }

    @Test
    public void testAddition() {
        assertEquals(30, App.add(10, 20));
    }

    @Test
    public void testMultiplication() {
        assertEquals(20, App.multiply(5, 4));
    }
}
