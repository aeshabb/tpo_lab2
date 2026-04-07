package ru.itmo.tpo.functions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.itmo.tpo.stubs.*;

import static org.junit.jupiter.api.Assertions.*;

class SystemFunctionTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-4;
    private SystemFunction sf;

    @BeforeEach
    void setUp() {
        sf = new SystemFunction();
    }

    @ParameterizedTest
    @ValueSource(doubles = {-0.5, -1.0, -2.0})
    void testTrigonometricPart(double x) {
        double expected = Math.sin(x) - Math.pow(Math.sin(x), 3) - 1 / Math.sin(x) + Math.cos(x);
        assertEquals(expected, sf.calculate(x, EPS), DELTA);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.5, 2.0, 5.0})
    void testLogarithmicPart(double x) {
        double lnX = Math.log(x);
        double log5X = Math.log(x) / Math.log(5);
        double inner = Math.pow(Math.pow(lnX, 3) + log5X, 3) / log5X;
        assertEquals(inner * inner, sf.calculate(x, EPS), Math.abs(inner * inner) * 0.01);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -3.141592653589793, 1.0})
    void testDiscontinuityPoints(double x) {
        assertTrue(Double.isNaN(sf.calculate(x, EPS)));
    }

    @Test
    void testDomain() {
        assertFalse(sf.isInDomain(0));
        assertFalse(sf.isInDomain(1.0));
        assertTrue(sf.isInDomain(-Math.PI / 2));
        assertTrue(sf.isInDomain(2.0));
    }

    @Test
    void testWithStubs() {
        SystemFunction stubSf = new SystemFunction(
                new SinStub(), new CosStub(), new CscStub(), new LnStub(), new Log5Stub());
        assertEquals(1.0, stubSf.calculate(-Math.PI / 2, EPS), 0.2);
        assertFalse(Double.isNaN(stubSf.calculate(5.0, EPS)));
    }
}
