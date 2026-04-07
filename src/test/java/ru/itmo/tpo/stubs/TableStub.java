package ru.itmo.tpo.stubs;

import ru.itmo.tpo.functions.Function;
import java.util.Map;
import java.util.TreeMap;

/**
 * Базовый класс для табличных заглушек с линейной интерполяцией.
 */
public abstract class TableStub implements Function {

    protected final TreeMap<Double, Double> table = new TreeMap<>();
    protected final double tolerance;

    public TableStub(double tolerance) {
        this.tolerance = tolerance;
        initializeTable();
    }

    protected abstract void initializeTable();

    @Override
    public double calculate(double x, double epsilon) {
        for (Map.Entry<Double, Double> entry : table.entrySet()) {
            if (Math.abs(entry.getKey() - x) < tolerance) {
                return entry.getValue();
            }
        }

        Map.Entry<Double, Double> lower = table.floorEntry(x);
        Map.Entry<Double, Double> upper = table.ceilingEntry(x);

        if (lower == null && upper == null) return Double.NaN;
        if (lower == null) return upper.getValue();
        if (upper == null) return lower.getValue();
        if (lower.getKey().equals(upper.getKey())) return lower.getValue();

        double t = (x - lower.getKey()) / (upper.getKey() - lower.getKey());
        return lower.getValue() + t * (upper.getValue() - lower.getValue());
    }

    protected void addValue(double x, double y) {
        table.put(x, y);
    }
}
