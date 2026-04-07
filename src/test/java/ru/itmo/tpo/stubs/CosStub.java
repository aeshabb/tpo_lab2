package ru.itmo.tpo.stubs;

public class CosStub extends TableStub {
    public CosStub() { super(1e-6); }

    @Override
    protected void initializeTable() {
        addValue(-2 * Math.PI, 1.0);
        addValue(-3 * Math.PI / 2, 0.0);
        addValue(-Math.PI, -1.0);
        addValue(-Math.PI / 2, 0.0);
        addValue(-Math.PI / 3, 0.5);
        addValue(0.0, 1.0);
        addValue(-1.0, Math.cos(-1.0));
        addValue(-2.0, Math.cos(-2.0));
    }

    @Override
    public boolean isInDomain(double x) {
        return !Double.isNaN(x) && !Double.isInfinite(x);
    }
}
