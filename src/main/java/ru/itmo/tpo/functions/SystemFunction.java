package ru.itmo.tpo.functions;

/**
 * Для x ≤ 0: sin(x) - sin³(x) - csc(x) + cos(x)
 * Для x > 0: ((ln(x)³ + log₅(x))³ / log₅(x))²
 */
public class SystemFunction implements Function {

    private final Function sin;
    private final Function cos;
    private final Function csc;
    private final Function ln;
    private final Function log5;

    public SystemFunction(Function sin, Function cos, Function csc, Function ln, Function log5) {
        this.sin = sin;
        this.cos = cos;
        this.csc = csc;
        this.ln = ln;
        this.log5 = log5;
    }

    public SystemFunction() {
        this.sin = new Sin();
        this.cos = new Cos(this.sin);
        this.csc = new Csc(this.sin);
        this.ln = new Ln();
        this.log5 = new Log5(this.ln);
    }

    @Override
    public double calculate(double x, double epsilon) {
        if (epsilon <= 0) {
            throw new IllegalArgumentException("Epsilon must be positive");
        }
        if (x <= 0) {
            return calculateTrigonometric(x, epsilon);
        } else {
            return calculateLogarithmic(x, epsilon);
        }
    }

    private double calculateTrigonometric(double x, double epsilon) {
        if (!csc.isInDomain(x)) {
            return Double.NaN;
        }

        double sinX = sin.calculate(x, epsilon);
        double sin3X = sinX * sinX * sinX;
        double cosX = cos.calculate(x, epsilon);
        double cscX = csc.calculate(x, epsilon);

        if (Double.isNaN(cscX)) {
            return Double.NaN;
        }

        return sinX - sin3X - cscX + cosX;
    }

    private double calculateLogarithmic(double x, double epsilon) {
        if (!ln.isInDomain(x) || !log5.isInDomain(x)) {
            return Double.NaN;
        }

        double lnX = ln.calculate(x, epsilon);
        double log5X = log5.calculate(x, epsilon);

        if (Math.abs(log5X) < epsilon) {
            return Double.NaN;
        }

        double ln3X = lnX * lnX * lnX;
        double numerator = ln3X + log5X;
        double inner = Math.pow(numerator, 3) / log5X;
        return inner * inner;
    }

    @Override
    public boolean isInDomain(double x) {
        if (Double.isNaN(x) || Double.isInfinite(x)) {
            return false;
        }
        if (x <= 0) {
            return csc.isInDomain(x);
        } else {
            return x != 1.0;
        }
    }
}
