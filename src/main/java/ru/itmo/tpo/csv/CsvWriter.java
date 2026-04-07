package ru.itmo.tpo.csv;

import ru.itmo.tpo.functions.Function;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;


public class CsvWriter {

    private final String separator;

    public CsvWriter() {
        this(";");
    }

    public CsvWriter(String separator) {
        this.separator = separator;
    }

    public void write(String filePath, Function function, double start, double end, double step, double epsilon) throws IOException {
        if (step <= 0) {
            throw new IllegalArgumentException("Step must be positive");
        }
        if (start > end) {
            throw new IllegalArgumentException("Start must be less than or equal to end");
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("X" + separator + "F(X)");

            double x = start;
            while (x <= end + step / 2) {
                double result = function.calculate(x, epsilon);
                writer.println(formatNumber(x) + separator + formatNumber(result));
                x += step;
            }
        }
    }


    public void write(String filePath, Function function, double start, double end, double step) throws IOException {
        write(filePath, function, start, end, step, 1e-10);
    }

    private String formatNumber(double value) {
        if (Double.isNaN(value)) {
            return "NaN";
        }
        if (Double.isInfinite(value)) {
            return value > 0 ? "Infinity" : "-Infinity";
        }
        return String.format("%.10f", value);
    }
}
