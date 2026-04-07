package ru.itmo.tpo.functions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class LnTest {

    private Ln ln;
    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-5;

    @BeforeEach
    void setUp() {
        ln = new Ln();
    }

    @ParameterizedTest
    @CsvSource({
            "1, 0",                    // граница: ln(1) = 0
            "2.718281828459045, 1.0",  // ключевое: ln(e) = 1
            "0.5, -0.6931471805599453" // класс (0, 1)
    })
    void testKeyPoints(double x, double expected) {
        assertEquals(expected, ln.calculate(x, EPS), DELTA);
    }

    @Test
    void testProductProperty() {
        assertEquals(ln.calculate(6, EPS), ln.calculate(2, EPS) + ln.calculate(3, EPS), DELTA);
    }

    @Test
    void testOutOfDomain() {
        assertTrue(Double.isNaN(ln.calculate(-1, EPS)));
        assertTrue(Double.isNaN(ln.calculate(0, EPS)));
    }

    @Test
    void testInvalidEpsilon() {
        assertThrows(IllegalArgumentException.class, () -> ln.calculate(1, 0));
    }
}
