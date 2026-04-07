package ru.itmo.tpo.functions;

/**
 * sin(x) = x - x³/3! + x⁵/5! - x⁷/7! + ...
 */
public class Sin implements Function {

    @Override
    public double calculate(double x, double epsilon) {
        if (epsilon <= 0) {
            throw new IllegalArgumentException("Epsilon must be positive");
        }

        x = normalizeAngle(x);

        double result = 0;
        double term = x;
        int n = 1;

        while (Math.abs(term) > epsilon) {
            result += term;
            term = -term * x * x / ((2 * n) * (2 * n + 1));
            n++;
            if (n > 1000) break;
        }

        return result;
    }

    private double normalizeAngle(double x) {
        while (x > Math.PI) x -= 2 * Math.PI;
        while (x < -Math.PI) x += 2 * Math.PI;
        return x;
    }

    @Override
    public boolean isInDomain(double x) {
        return !Double.isNaN(x) && !Double.isInfinite(x);
    }
}
