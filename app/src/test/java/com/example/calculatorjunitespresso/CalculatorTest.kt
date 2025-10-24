package com.example.calculatorjunitespresso

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorTest {
    private val calculator = Calculator()

    @Test
    fun testAddition() {
        val result = calculator.add(5, 3)
        assertEquals(8, result)
    }

    @Test
    fun testSubtraction() {
        val result = calculator.subtract(10, 4)
        assertEquals(6, result)
    }

    @Test
    fun testMultiplication() {
        val result = calculator.multiply(3, 7)
        assertEquals(21, result)
    }

    @Test
    fun testDivision() {
        val result = calculator.divide(10, 2)
        assertEquals(5, result)
    }

    @Test(expected = IllegalArgumentException::class)
    fun testDivisionByZero() {
        calculator.divide(5, 0)
    }
}