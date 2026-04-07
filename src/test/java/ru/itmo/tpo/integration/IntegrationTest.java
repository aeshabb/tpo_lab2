package ru.itmo.tpo.integration;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import ru.itmo.tpo.functions.*;
import ru.itmo.tpo.stubs.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Интеграционные тесты. Стратегия: Bottom-Up
 *
 * Level 0: Sin, Ln (базовые)
 * Level 1: Cos(Sin), Csc(Sin), Log5(Ln)
 * Level 2: SystemFunction
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class IntegrationTest {

    private static final double EPS = 1e-6;
    private static final double DELTA = 1e-4;

    @Nested
    @Order(1)
    class Level0_BaseModules {
        @Test
        void testBaseFunctions() {
            assertEquals(0.0, new Sin().calculate(0, EPS), DELTA);
            assertEquals(0.0, new Ln().calculate(1, EPS), DELTA);
        }
    }

    @Nested
    @Order(2)
    class Level1_DerivedModules {
        @Test
        void testDerivedFunctions() {
            Sin sin = new Sin();
            assertEquals(1.0, new Cos(sin).calculate(0, EPS), DELTA);
            assertEquals(-1.0, new Csc(sin).calculate(-Math.PI / 2, EPS), DELTA);
            assertEquals(1.0, new Log5(new Ln()).calculate(5, EPS), DELTA);
        }
    }

    @Nested
    @Order(3)
    class Level2_SystemFunction {

        @Test
        void testAllStubs() {
            SystemFunction sf = new SystemFunction(
                    new SinStub(), new CosStub(), new CscStub(), new LnStub(), new Log5Stub());
            assertEquals(1.0, sf.calculate(-Math.PI / 2, EPS), 0.2);
        }

        @Test
        void testPartialTrigIntegration() {
            Sin sin = new Sin();
            Cos cos = new Cos(sin);
            Csc csc = new Csc(sin);

            // Sin -> Sin+Cos -> Sin+Cos+Csc
            assertFalse(Double.isNaN(new SystemFunction(
                    sin, new CosStub(), new CscStub(), new LnStub(), new Log5Stub()).calculate(-1.0, EPS)));
            assertFalse(Double.isNaN(new SystemFunction(
                    sin, cos, new CscStub(), new LnStub(), new Log5Stub()).calculate(-1.0, EPS)));

            SystemFunction sf = new SystemFunction(sin, cos, csc, new LnStub(), new Log5Stub());
            double expected = Math.sin(-1.0) - Math.pow(Math.sin(-1.0), 3) - 1 / Math.sin(-1.0) + Math.cos(-1.0);
            assertEquals(expected, sf.calculate(-1.0, EPS), DELTA);
        }

        @Test
        void testPartialLogIntegration() {
            Ln ln = new Ln();
            Log5 log5 = new Log5(ln);

            // Ln -> Ln+Log5
            assertFalse(Double.isNaN(new SystemFunction(
                    new SinStub(), new CosStub(), new CscStub(), ln, new Log5Stub()).calculate(2.0, EPS)));

            SystemFunction sf = new SystemFunction(new SinStub(), new CosStub(), new CscStub(), ln, log5);
            double lnX = Math.log(2), log5X = lnX / Math.log(5);
            double inner = Math.pow(Math.pow(lnX, 3) + log5X, 3) / log5X;
            assertEquals(inner * inner, sf.calculate(2.0, EPS), Math.abs(inner * inner) * 0.01);
        }

        @ParameterizedTest
        @ValueSource(doubles = {-1.0, 2.0})
        void testFullIntegration(double x) {
            SystemFunction sf = new SystemFunction();
            if (x <= 0) {
                double expected = Math.sin(x) - Math.pow(Math.sin(x), 3) - 1 / Math.sin(x) + Math.cos(x);
                assertEquals(expected, sf.calculate(x, EPS), DELTA);
            } else {
                double lnX = Math.log(x), log5X = lnX / Math.log(5);
                double inner = Math.pow(Math.pow(lnX, 3) + log5X, 3) / log5X;
                assertEquals(inner * inner, sf.calculate(x, EPS), Math.abs(inner * inner) * 0.01);
            }
        }

        @ParameterizedTest
        @ValueSource(doubles = {0, 1.0})
        void testDiscontinuities(double x) {
            assertTrue(Double.isNaN(new SystemFunction().calculate(x, EPS)));
        }
    }

    @Nested
    @Order(4)
    class EquivalenceClasses {
        @Test
        void testEquivalenceClasses() {
            SystemFunction sf = new SystemFunction();
            // Тригонометрическая: (-π/2, 0), (-π, -π/2)
            assertFalse(Double.isNaN(sf.calculate(-0.3, EPS)));
            assertFalse(Double.isNaN(sf.calculate(-2.0, EPS)));
            // Логарифмическая: (0, 1), (1, +∞)
            assertFalse(Double.isNaN(sf.calculate(0.5, EPS)));
            assertFalse(Double.isNaN(sf.calculate(5.0, EPS)));
        }
    }
}
