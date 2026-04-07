package ru.itmo.tpo.functions;

/**
 * csc(x) = 1/sin(x)
 * Область определения: x ≠ πn
 */
public class Csc implements Function {

    private final Function sin;

    public Csc(Function sin) {
        this.sin = sin;
    }

    @Override
    public double calculate(double x, double epsilon) {
        if (epsilon <= 0) {
            throw new IllegalArgumentException("Epsilon must be positive");
        }
        if (!isInDomain(x)) {
            return Double.NaN;
        }

        double sinValue = sin.calculate(x, epsilon);
        if (Math.abs(sinValue) < epsilon) {
            return Double.NaN;
        }
        return 1.0 / sinValue;
    }

    @Override
    public boolean isInDomain(double x) {
        if (Double.isNaN(x) || Double.isInfinite(x)) {
            return false;
        }
        double remainder = Math.abs(x % Math.PI);
        return remainder > 1e-10 && remainder < Math.PI - 1e-10;
    }
}
