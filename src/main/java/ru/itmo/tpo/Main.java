package ru.itmo.tpo;

import ru.itmo.tpo.csv.CsvWriter;
import ru.itmo.tpo.functions.*;

import java.io.File;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        Sin sin = new Sin();
        Cos cos = new Cos(sin);
        Csc csc = new Csc(sin);
        Ln ln = new Ln();
        Log5 log5 = new Log5(ln);
        SystemFunction systemFunction = new SystemFunction(sin, cos, csc, ln, log5);

        double epsilon = 1e-6;
        CsvWriter csvWriter = new CsvWriter();
        String outputDir = "output/";

        new File(outputDir).mkdirs();

        try {
            csvWriter.write(outputDir + "sin.csv", sin, -2 * Math.PI, 0, 0.1, epsilon);
            System.out.println("sin.csv");

            csvWriter.write(outputDir + "cos.csv", cos, -2 * Math.PI, 0, 0.1, epsilon);
            System.out.println("cos.csv");

            csvWriter.write(outputDir + "csc.csv", csc, -2 * Math.PI + 0.1, -0.1, 0.1, epsilon);
            System.out.println("csc.csv");

            csvWriter.write(outputDir + "ln.csv", ln, 0.1, 10, 0.1, epsilon);
            System.out.println("ln.csv");

            csvWriter.write(outputDir + "log5.csv", log5, 0.1, 10, 0.1, epsilon);
            System.out.println("log5.csv");

            csvWriter.write(outputDir + "system_negative.csv", systemFunction, -5, -0.1, 0.1, epsilon);
            System.out.println("system_negative.csv");

            csvWriter.write(outputDir + "system_positive.csv", systemFunction, 0.1, 10, 0.1, epsilon);
            System.out.println("system_positive.csv");

            System.out.println("\nВсе файлы записаны в: " + outputDir);

        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}
