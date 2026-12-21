package com.example.testapp

import kotlin.math.roundToInt

object TipCalculator {

    fun calculateTip(bill: Double, percent: Int): Double {
        require(bill >= 0) { "Счёт не может быть отрицательным" }
        require(percent >= 0) { "Процент не может быть отрицательным" }

        return roundToCents(bill * percent / 100.0)
    }

    fun calculateTotal(bill: Double, percent: Int): Double {
        return roundToCents(bill + calculateTip(bill, percent))
    }

    private fun roundToCents(value: Double): Double {
        return (value * 100).roundToInt() / 100.0
    }
}
