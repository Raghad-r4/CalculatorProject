import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    private static Calculator calculator;

    @BeforeAll
    public static void setUp() {
        calculator = new Calculator();
        System.out.println("Calculator has been initialized");
    }

    @Test
    public void testAddPositiveNumbers() {
        int result = calculator.add(10, 5);
        assertEquals(15, result, "10 + 5 should equal 15");
    }

    @Test
    public void testAddPositiveAndNegative() {
        int result = calculator.add(7, -3);
        assertEquals(4, result, "7 + (-3) should equal 4");
    }

    @Test
    public void testAddNegativeNumbers() {
        int result = calculator.add(-4, -6);
        assertEquals(-10, result, "-4 + (-6) should equal -10");
    }

    @Test
    public void testAddWithZero() {
        int result = calculator.add(8, 0);
        assertEquals(8, result, "8 + 0 should equal 8");
    }

    @Test
    public void testResultIsNotIncorrect() {
        int result = calculator.add(3, 2);
        assertEquals(10, result, "3 + 2 should equal 5");
    }
}
