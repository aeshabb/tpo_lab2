package ru.itmo.tpo.functions;

/**
 * cos(x) = sin(π/2 - x)
 */
public class Cos implements Function {

    private final Function sin;

    public Cos(Function sin) {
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
        return sin.calculate(Math.PI / 2 - x, epsilon);
    }

    @Override
    public boolean isInDomain(double x) {
        return !Double.isNaN(x) && !Double.isInfinite(x);
    }
}
