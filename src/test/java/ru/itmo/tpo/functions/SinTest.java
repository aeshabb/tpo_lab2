package ru.itmo.tpo.functions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class SinTest {

    private Sin sin;
    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-5;

    @BeforeEach
    void setUp() {
        sin = new Sin();
    }

    @ParameterizedTest
    @CsvSource({
            "0, 0",                        // нуль
            "-1.5707963267948966, -1.0",   // -π/2 (минимум)
            "-3.141592653589793, 0.0",     // -π (нуль)
            "-4.71238898038469, 1.0"       // -3π/2 (максимум)
    })
    void testKeyPoints(double x, double expected) {
        assertEquals(expected, sin.calculate(x, EPS), DELTA);
    }

    @Test
    void testOddFunction() {
        assertEquals(-sin.calculate(1.0, EPS), sin.calculate(-1.0, EPS), DELTA);
    }

    @Test
    void testInvalidEpsilon() {
        assertThrows(IllegalArgumentException.class, () -> sin.calculate(0, 0));
    }

    @Test
    void testDomain() {
        assertTrue(sin.isInDomain(0));
        assertFalse(sin.isInDomain(Double.NaN));
    }
}
