package ru.itmo.tpo.stubs;

public class CscStub extends TableStub {
    public CscStub() { super(1e-6); }

    @Override
    protected void initializeTable() {
        addValue(-3 * Math.PI / 2, 1.0);
        addValue(-Math.PI / 2, -1.0);
        addValue(-Math.PI / 3, -2.0 / Math.sqrt(3));
        addValue(-Math.PI / 6, -2.0);
        addValue(-1.0, 1.0 / Math.sin(-1.0));
        addValue(-2.0, 1.0 / Math.sin(-2.0));
    }

    @Override
    public boolean isInDomain(double x) {
        if (Double.isNaN(x) || Double.isInfinite(x)) return false;
        double remainder = Math.abs(x % Math.PI);
        return remainder > 1e-10 && remainder < Math.PI - 1e-10;
    }
}
