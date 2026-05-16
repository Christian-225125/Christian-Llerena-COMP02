package com.llerena;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class MainTest {

    @Test
    void testMainClassLoads() {
        assertNotNull(new Main());
    }
}
