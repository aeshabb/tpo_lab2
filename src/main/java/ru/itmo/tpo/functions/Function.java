package ru.itmo.tpo.functions;

public interface Function {
    double calculate(double x, double epsilon);

    default boolean isInDomain(double x) {
        return true;
    }
}
