package ru.itmo.tpo.functions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.itmo.tpo.stubs.LnStub;

import static org.junit.jupiter.api.Assertions.*;

class Log5Test {

    private Log5 log5;
    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-5;

    @BeforeEach
    void setUp() {
        log5 = new Log5(new Ln());
    }

    @ParameterizedTest
    @CsvSource({
            "1, 0",
            "5, 1",
            "25, 2"
    })
    void testKeyPoints(double x, double expected) {
        assertEquals(expected, log5.calculate(x, EPS), DELTA);
    }

    @Test
    void testOutOfDomain() {
        assertTrue(Double.isNaN(log5.calculate(-1, EPS)));
        assertTrue(Double.isNaN(log5.calculate(0, EPS)));
    }

    @Test
    void testWithStub() {
        assertEquals(1.0, new Log5(new LnStub()).calculate(5, EPS), 0.1);
    }

    @Test
    void testDomain() {
        assertTrue(log5.isInDomain(1));
        assertFalse(log5.isInDomain(0));
    }
}
