package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Sidorin Aleksei
 * @version 1.0
 * @since 06.11.2025
 */
class MainTest {

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testOutputOrder() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        try {
            Main.main(new String[]{});

            String output = outputStream.toString();
            String[] lines = output.split("\r?\n");

            assertTrue(lines[lines.length - 1].contains("End"));

            int oddCount = 0;
            int evenCount = 0;

            for (String line : lines) {
                if (line.contains("Нечетный")) {
                    oddCount++;
                    String numberStr = line.replaceAll(".*?(\\d+)$", "$1");
                    int number = Integer.parseInt(numberStr);
                    assertTrue(number % 2 == 1, "Нечетное число должно быть нечетным: " + number);
                } else if (line.contains("Четный")) {
                    evenCount++;
                    String numberStr = line.replaceAll(".*?(\\d+)$", "$1");
                    int number = Integer.parseInt(numberStr);
                    assertTrue(number % 2 == 0, "Четное число должно быть четным: " + number);
                }
            }

            assertEquals(5, oddCount, "Должно быть 5 нечетных чисел");
            assertEquals(5, evenCount, "Должно быть 5 четных чисел");

        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    @Timeout(value = 5, unit = TimeUnit.SECONDS)
    void testThreadsCompletion() {
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }
}