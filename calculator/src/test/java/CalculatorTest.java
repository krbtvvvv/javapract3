import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CalculatorTest {

    private static final double DELTA = 0.0001; // допуск для порівняння double

    private final Calculator calc = new Calculator();

    // ---------- 1. Базові операції ----------

    @Test
    void testAdd() {
        assertEquals(8.0, calc.add(5, 3), DELTA);
    }

    @Test
    void testSubtract() {
        assertEquals(2.0, calc.subtract(5, 3), DELTA);
    }

    @Test
    void testMultiply() {
        assertEquals(15.0, calc.multiply(5, 3), DELTA);
    }

    @Test
    void testDivide() {
        assertEquals(2.5, calc.divide(5, 2), DELTA);
    }

    @Test
    void testSqrt() throws InvalidInputException {
        assertEquals(8.0, calc.sqrt(64), DELTA);
        assertEquals(0.0, calc.sqrt(0), DELTA); // нуль — коректне значення
    }

    // ---------- 2. Ділення на нуль ----------

    @Test
    void testDivideByZeroThrowsArithmeticException() {
        ArithmeticException e = assertThrows(ArithmeticException.class, () -> calc.divide(22, 0));
        assertEquals("Ділення на нуль неможливе!", e.getMessage());
    }

    // ---------- 3. Власне виключення InvalidInputException ----------

    @Test
    void testSqrtOfNegativeThrowsInvalidInputException() {
        InvalidInputException e = assertThrows(InvalidInputException.class, () -> calc.sqrt(-4));
        assertTrue(e.getMessage().contains("від'ємного"));
    }

    // ---------- 4. Перевірка всієї програми через main (введення користувача) ----------

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream output;

    @BeforeEach
    void redirectOutput() {
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8)); // перехоплюємо вивід
    }

    @AfterEach
    void restoreStreams() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    /** Запускає main так, ніби користувач ввів input з клавіатури, і повертає те, що вивела програма. */
    private String runMain(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        Main.main(new String[0]);
        return output.toString(StandardCharsets.UTF_8);
    }

    @Test
    void testMainAddition() {
        String out = runMain("5\n+\n3\n");
        assertTrue(out.contains("Результат: 8.0"));
    }

    @Test
    void testMainDivisionByZero() {
        String out = runMain("22\n/\n0\n");
        assertTrue(out.contains("Математична помилка: Ділення на нуль неможливе!"));
    }

    @Test
    void testMainNegativeSqrt() {
        String out = runMain("-4\nsqrt\n");
        assertTrue(out.contains("Помилка вхідних даних"));
    }

    // Невірні вхідні дані: рядки замість чисел (і в першому, і в другому числі)
    @ParameterizedTest(name = "[{index}] введення \"{0}\"")
    @ValueSource(strings = {
            "abc\n",          // текст замість першого числа
            "33\n-\nмесси\n"  // текст замість другого числа
    })
    void testMainStringInsteadOfNumber(String input) {
        String out = runMain(input);
        assertTrue(out.contains("Помилка введення: Будь ласка, введіть число."));
    }

    @Test
    void testMainUnknownOperation() {
        String out = runMain("5\n%\n3\n");
        assertTrue(out.contains("Невідома операція"));
    }

    // finally виконується ЗАВЖДИ — і при успіху, і при будь-якій помилці
    @ParameterizedTest(name = "[{index}] finally для \"{0}\"")
    @ValueSource(strings = {"5\n+\n3\n", "22\n/\n0\n", "-4\nsqrt\n", "abc\n"})
    void testFinallyMessageAlwaysPrinted(String input) {
        String out = runMain(input);
        assertTrue(out.contains("--- Завершення обробки запиту ---"));
    }
}
