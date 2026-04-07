package ru.itmo.tpo.csv;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.itmo.tpo.functions.Sin;
import ru.itmo.tpo.functions.SystemFunction;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для CsvWriter
 */
class CsvWriterTest {

    private CsvWriter csvWriter;
    private Path tempFile;

    @BeforeEach
    void setUp() throws IOException {
        csvWriter = new CsvWriter();
        tempFile = Files.createTempFile("test_output", ".csv");
    }

    @AfterEach
    void tearDown() throws IOException {
        Files.deleteIfExists(tempFile);
    }

    @Test
    @DisplayName("Запись значений синуса в CSV")
    void testWriteSin() throws IOException {
        Sin sin = new Sin();
        csvWriter.write(tempFile.toString(), sin, -Math.PI, 0, Math.PI / 4, 1e-6);

        List<String> lines = Files.readAllLines(tempFile);
        assertEquals(6, lines.size()); // header + 5 точек
        assertEquals("X;F(X)", lines.get(0));
    }

    @Test
    @DisplayName("Запись с кастомным разделителем")
    void testWriteCustomSeparator() throws IOException {
        CsvWriter semicolonWriter = new CsvWriter(";");
        Sin sin = new Sin();
        semicolonWriter.write(tempFile.toString(), sin, -1, 0, 0.5, 1e-6);

        List<String> lines = Files.readAllLines(tempFile);
        assertTrue(lines.get(0).contains(";"));
    }

    @Test
    @DisplayName("Запись SystemFunction")
    void testWriteSystemFunction() throws IOException {
        SystemFunction systemFunction = new SystemFunction();
        csvWriter.write(tempFile.toString(), systemFunction, -2, 2, 0.5, 1e-6);

        List<String> lines = Files.readAllLines(tempFile);
        assertTrue(lines.size() > 1);
    }

    @Test
    @DisplayName("Исключение при неверном шаге")
    void testInvalidStep() {
        Sin sin = new Sin();
        assertThrows(IllegalArgumentException.class,
                () -> csvWriter.write(tempFile.toString(), sin, 0, 1, 0, 1e-6));
        assertThrows(IllegalArgumentException.class,
                () -> csvWriter.write(tempFile.toString(), sin, 0, 1, -0.1, 1e-6));
    }

    @Test
    @DisplayName("Исключение при неверном диапазоне")
    void testInvalidRange() {
        Sin sin = new Sin();
        assertThrows(IllegalArgumentException.class,
                () -> csvWriter.write(tempFile.toString(), sin, 1, 0, 0.1, 1e-6));
    }

    @Test
    @DisplayName("Корректная обработка NaN значений")
    void testNaNHandling() throws IOException {
        SystemFunction systemFunction = new SystemFunction();
        // x = 0 и x = 1 дают NaN
        csvWriter.write(tempFile.toString(), systemFunction, -0.5, 1.5, 0.5, 1e-6);

        List<String> lines = Files.readAllLines(tempFile);
        boolean hasNaN = lines.stream().anyMatch(line -> line.contains("NaN"));
        assertTrue(hasNaN, "Файл должен содержать NaN для недопустимых значений");
    }
}
