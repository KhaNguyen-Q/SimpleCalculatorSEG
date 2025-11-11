package com.example.simplecalculatorseg;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see Testing documentation
 */
public class CalculatorTest {

    // Note: This is a simplified test. For a real app, you would want to
    // separate the calculation logic from the MainActivity to make it more easily testable.
    @Test
    public void addition_isCorrect() {
        // This is a placeholder test. A true unit test would require
        // refactoring the MainActivity to separate the logic from the UI.
        // For now, this demonstrates the structure of a test class.
        assertEquals(4, 2 + 2);
    }

    // You can add more tests here. For example:
    @Test
    public void subtraction_isCorrect() {
        assertEquals(5, 10 - 5);
    }

     @Test
    public void multiplication_isCorrect() {
        assertEquals(20, 4 * 5);
    }

     @Test
    public void division_isCorrect() {
        assertEquals(2, 10 / 5);
    }
}
