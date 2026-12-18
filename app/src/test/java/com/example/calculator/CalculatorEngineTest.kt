package com.example.calculator

import com.example.calculator.logic.CalculatorEngine
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorEngineTest {

    @Test
    fun testAddition() {
        val result = CalculatorEngine.evaluate("15 + 25")
        assertEquals("40", result)
    }

    @Test
    fun testSubtraction() {
        val result = CalculatorEngine.evaluate("50 - 18")
        assertEquals("32", result)
    }

    @Test
    fun testMultiplication() {
        val result = CalculatorEngine.evaluate("6 × 7")
        assertEquals("42", result)
    }

    @Test
    fun testDivision() {
        val result = CalculatorEngine.evaluate("100 ÷ 4")
        assertEquals("25", result)
    }

    @Test
    fun testOrderOfOperations() {
        // 2 + 3 * 4 = 14
        val result = CalculatorEngine.evaluate("2 + 3 × 4")
        assertEquals("14", result)
    }

    @Test
    fun testDecimalPrecision() {
        val result = CalculatorEngine.evaluate("0.1 + 0.2")
        assertEquals("0.3", result)
    }

    @Test
    fun testDivisionByZero() {
        val result = CalculatorEngine.evaluate("10 ÷ 0")
        assertEquals("Error", result)
    }

    @Test
    fun testPercentage() {
        val result = CalculatorEngine.evaluate("50%")
        assertEquals("0.5", result)
    }
}
