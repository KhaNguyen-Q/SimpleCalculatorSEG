package com.example.simplecalculatorseg;

import static org.junit.Assert.*;
import org.junit.Test;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

/**
 * This class tests the evaluation of mathematical expressions from a string.
 * It uses Java's built-in JavaScript engine (Nashorn) to perform the evaluation.
 */
public class EvaluateTest {

    // This is a helper method that should ideally be in its own class
    // in the main source set (e.g., a class called "CalculatorEngine.java").
    private Object evaluateExpression(String expression) throws ScriptException {
        // The calculator in MainActivity uses 'x' for multiplication, but the script engine needs '*'.
        String sanitizedExpression = expression.replace('x', '*');
        
        ScriptEngineManager manager = new ScriptEngineManager();
        ScriptEngine engine = manager.getEngineByName("js"); // "js" refers to the JavaScript engine
        return engine.eval(sanitizedExpression);
    }

    @Test
    public void testAddition() throws ScriptException {
        // Test simple addition
        assertEquals(4.0, (double) evaluateExpression("2+2"), 0.001);
    }

    @Test
    public void testSubtraction() throws ScriptException {
        // Test simple subtraction
        assertEquals(5.0, (double) evaluateExpression("10-5"), 0.001);
    }

    @Test
    public void testMultiplication() throws ScriptException {
        // Test simple multiplication, using 'x' as the UI does
        assertEquals(20.0, (double) evaluateExpression("4x5"), 0.001);
    }

    @Test
    public void testDivision() throws ScriptException {
        // Test simple division
        assertEquals(2.0, (double) evaluateExpression("10/2"), 0.001);
    }

    @Test
    public void testComplexExpression() throws ScriptException {
        // Test a more complex expression
        assertEquals(17.0, (double) evaluateExpression("5+3x4"), 0.001);
    }

    @Test
    public void testDivisionByZero() throws ScriptException {
        // Division by zero in JavaScript results in "Infinity"
        Object result = evaluateExpression("5/0");
        assertEquals("Infinity", result.toString());
    }

    @Test(expected = ScriptException.class)
    public void testInvalidExpression() throws ScriptException {
        // Test an expression that should fail to parse
        evaluateExpression("5++2");
    }
}