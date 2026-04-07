package ru.itmo.tpo.stubs;

public class LnStub extends TableStub {
    public LnStub() { super(1e-6); }

    @Override
    protected void initializeTable() {
        addValue(0.5, Math.log(0.5));
        addValue(1.0, 0.0);
        addValue(2.0, Math.log(2));
        addValue(Math.E, 1.0);
        addValue(5.0, Math.log(5));
        addValue(10.0, Math.log(10));
    }

    @Override
    public boolean isInDomain(double x) {
        return x > 0 && !Double.isNaN(x) && !Double.isInfinite(x);
    }
}
