package com.example.simplecalculatorseg;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit tests for the Calculator class, which uses the exp4j library.
 */
public class ExampleUnitTest {

    /**
     * Tests the evaluate method with a simple addition expression.
     */
    @Test
    public void addition_isCorrect() {
        try {
            // We expect 2 + 2 to be 4.0
            assertEquals(4.0, Calculator.evaluate("2+2"), 0.001);
        } catch (IllegalArgumentException e) {
            // If an exception is thrown, the test fails.
            fail("IllegalArgumentException was thrown: " + e.getMessage());
        }
    }

    /**
     * Tests the evaluate method with a multiplication expression.
     */
    @Test
    public void testMultiplication() {
        try {
            // We expect 5 x 4 to be 20.0
            // The evaluate method will convert 'x' to '*'.
            assertEquals(20.0, Calculator.evaluate("5x4"), 0.001);
        } catch (IllegalArgumentException e) {
            fail("IllegalArgumentException was thrown: " + e.getMessage());
        }
    }

    /**
     * Tests the evaluate method with a division expression.
     */
    @Test
    public void testDivision() {
        try {
            // We expect 10 / 2 to be 5.0
            // The evaluate method will convert '÷' to '/'.
            assertEquals(5.0, Calculator.evaluate("10÷2"), 0.001);
        } catch (IllegalArgumentException e) {
            fail("IllegalArgumentException was thrown: " + e.getMessage());
        }
    }

    /**
     * Tests that an invalid expression throws an IllegalArgumentException.
     */
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidExpression() {
        // This expression is invalid, so we expect an exception.
        Calculator.evaluate("2++2");
    }
}