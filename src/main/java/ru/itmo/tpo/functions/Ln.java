package ru.itmo.tpo.functions;

/**
 * ln(x) = 2 * (t + t³/3 + t⁵/5 + ...), где t = (x-1)/(x+1)
 */
public class Ln implements Function {

    @Override
    public double calculate(double x, double epsilon) {
        if (epsilon <= 0) {
            throw new IllegalArgumentException("Epsilon must be positive");
        }

        if (!isInDomain(x)) {
            return Double.NaN;
        }

        if (x == 1) {
            return 0;
        }

        int k = 0;
        double adjustedX = x;

        while (adjustedX > 2) {
            adjustedX /= Math.E;
            k++;
        }
        while (adjustedX < 0.5) {
            adjustedX *= Math.E;
            k--;
        }

        double t = (adjustedX - 1) / (adjustedX + 1);
        double t2 = t * t;
        double term = t;
        double result = 0;
        int n = 1;

        while (Math.abs(term) > epsilon / 10) {
            result += term / n;
            term *= t2;
            n += 2;
            if (n > 2000) break;
        }

        return 2 * result + k;
    }

    @Override
    public boolean isInDomain(double x) {
        return x > 0 && !Double.isNaN(x) && !Double.isInfinite(x);
    }
}
