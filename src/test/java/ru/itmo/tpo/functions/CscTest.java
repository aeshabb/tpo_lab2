package ru.itmo.tpo.functions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import ru.itmo.tpo.stubs.SinStub;

import static org.junit.jupiter.api.Assertions.*;

class CscTest {

    private Csc csc;
    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-5;

    @BeforeEach
    void setUp() {
        csc = new Csc(new Sin());
    }

    @ParameterizedTest
    @CsvSource({
            "-1.5707963267948966, -1.0",
            "-4.71238898038469, 1.0"
    })
    void testKeyPoints(double x, double expected) {
        assertEquals(expected, csc.calculate(x, EPS), DELTA);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -3.141592653589793})
    void testDiscontinuityPoints(double x) {
        assertTrue(Double.isNaN(csc.calculate(x, EPS)));
    }

    @Test
    void testReciprocalIdentity() {
        Sin sin = new Sin();
        assertEquals(1.0, sin.calculate(-1.0, EPS) * csc.calculate(-1.0, EPS), DELTA);
    }

    @Test
    void testWithStub() {
        assertEquals(-1.0, new Csc(new SinStub()).calculate(-Math.PI / 2, EPS), 0.1);
    }

    @Test
    void testDomain() {
        assertFalse(csc.isInDomain(0));
        assertTrue(csc.isInDomain(-Math.PI / 2));
    }
}
