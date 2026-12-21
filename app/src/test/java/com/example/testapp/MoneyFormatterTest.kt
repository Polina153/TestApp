package com.example.testapp

import org.junit.Assert.assertEquals
import org.junit.Test

class MoneyFormatterTest {

    @Test
    fun format_wholeNumber_addsTwoDecimals() {
        assertEquals("10.00", MoneyFormatter.format(10.0))
    }

    @Test
    fun format_longFraction_roundsToTwoDecimals() {
        assertEquals("3.00", MoneyFormatter.format(2.999))
    }
}
