package ru.itmo.tpo.stubs;

public class SinStub extends TableStub {
    public SinStub() { super(1e-6); }

    @Override
    protected void initializeTable() {
        addValue(-2 * Math.PI, 0.0);
        addValue(-3 * Math.PI / 2, 1.0);
        addValue(-Math.PI, 0.0);
        addValue(-Math.PI / 2, -1.0);
        addValue(-Math.PI / 3, -Math.sqrt(3) / 2);
        addValue(-Math.PI / 6, -0.5);
        addValue(0.0, 0.0);
        addValue(Math.PI / 6, 0.5);
        addValue(Math.PI / 3, Math.sqrt(3) / 2);
        addValue(Math.PI / 2, 1.0);
        addValue(Math.PI, 0.0);
        addValue(-1.0, Math.sin(-1.0));
        addValue(-2.0, Math.sin(-2.0));
    }

    @Override
    public boolean isInDomain(double x) {
        return !Double.isNaN(x) && !Double.isInfinite(x);
    }
}
