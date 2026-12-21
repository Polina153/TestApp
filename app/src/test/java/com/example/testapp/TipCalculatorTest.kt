package com.example.testapp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class TipCalculatorTest {

    private val delta = 0.001

    @Test
    fun calculateTip_standardValues_returnsTenPercent() {
        assertEquals(10.0, TipCalculator.calculateTip(100.0, 10), delta)
    }

    @Test
    fun calculateTip_zeroPercent_returnsZero() {
        assertEquals(0.0, TipCalculator.calculateTip(250.0, 0), delta)
    }

    @Test
    fun calculateTip_fractionalResult_roundsToCents() {
        assertEquals(3.0, TipCalculator.calculateTip(19.99, 15), delta)
    }

    @Test
    fun calculateTotal_addsTipToBill() {
        assertEquals(110.0, TipCalculator.calculateTotal(100.0, 10), delta)
    }

    @Test
    fun calculateTotal_fractionalValues_roundsToCents() {
        assertEquals(67.09, TipCalculator.calculateTotal(59.90, 12), delta)
    }

    @Test
    fun calculateTip_negativeBill_throwsException() {
        assertThrows(IllegalArgumentException::class.java) {
            TipCalculator.calculateTip(-1.0, 10)
        }
    }
}
