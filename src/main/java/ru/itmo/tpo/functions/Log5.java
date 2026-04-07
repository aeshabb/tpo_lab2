package ru.itmo.tpo.functions;

/**
 * log₅(x) = ln(x) / ln(5)
 */
public class Log5 implements Function {

    private final Function ln;

    public Log5(Function ln) {
        this.ln = ln;
    }

    @Override
    public double calculate(double x, double epsilon) {
        if (epsilon <= 0) {
            throw new IllegalArgumentException("Epsilon must be positive");
        }
        if (!isInDomain(x)) {
            return Double.NaN;
        }

        double lnX = ln.calculate(x, epsilon);
        double ln5 = ln.calculate(5, epsilon);
        return lnX / ln5;
    }

    @Override
    public boolean isInDomain(double x) {
        return x > 0 && !Double.isNaN(x) && !Double.isInfinite(x);
    }
}
