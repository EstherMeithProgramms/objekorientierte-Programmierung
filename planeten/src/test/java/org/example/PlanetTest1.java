package org.example;

import org.junit.Test;

import static org.junit.Assert.*;

public class PlanetTest1 {

    @Test
    public void testGetNumberOfMoons() {
        assertEquals(2, Planet.MARS.getNumberOfMoons());
        assertEquals(1, Planet.ERDE.getNumberOfMoons());
    }

    @Test
    public void testIsCloserToSunThan() {
        assertTrue(Planet.ERDE.isCloserToSunThan(Planet.MARS));
        assertFalse(Planet.MARS.isCloserToSunThan(Planet.ERDE));
    }
}
