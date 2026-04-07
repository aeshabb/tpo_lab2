package ru.itmo.tpo.functions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import ru.itmo.tpo.stubs.SinStub;

import static org.junit.jupiter.api.Assertions.*;

class CosTest {

    private Cos cos;
    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-5;

    @BeforeEach
    void setUp() {
        cos = new Cos(new Sin());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1.0",
            "-1.5707963267948966, 0.0",
            "-3.141592653589793, -1.0"
    })
    void testKeyPoints(double x, double expected) {
        assertEquals(expected, cos.calculate(x, EPS), DELTA);
    }

    @Test
    void testPythagoreanIdentity() {
        Sin sin = new Sin();
        double x = -1.5;
        assertEquals(1.0, sin.calculate(x, EPS) * sin.calculate(x, EPS)
                + cos.calculate(x, EPS) * cos.calculate(x, EPS), DELTA);
    }

    @Test
    void testWithStub() {
        assertEquals(1.0, new Cos(new SinStub()).calculate(0, EPS), 0.1);
    }

    @Test
    void testInvalidEpsilon() {
        assertThrows(IllegalArgumentException.class, () -> cos.calculate(0, 0));
    }
}
