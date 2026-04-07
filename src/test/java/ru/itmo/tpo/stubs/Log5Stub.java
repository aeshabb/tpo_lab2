package ru.itmo.tpo.stubs;

public class Log5Stub extends TableStub {
    private static final double LN5 = Math.log(5);

    public Log5Stub() { super(1e-6); }

    @Override
    protected void initializeTable() {
        addValue(0.2, -1.0);
        addValue(0.5, Math.log(0.5) / LN5);
        addValue(1.0, 0.0);
        addValue(2.0, Math.log(2) / LN5);
        addValue(5.0, 1.0);
        addValue(25.0, 2.0);
    }

    @Override
    public boolean isInDomain(double x) {
        return x > 0 && !Double.isNaN(x) && !Double.isInfinite(x);
    }
}
