package com.example.testapp

import java.util.Locale

object MoneyFormatter {

    // Фиксированная локаль нужна, чтобы тесты не зависели от настроек устройства
    fun format(value: Double): String {
        return String.format(Locale.US, "%.2f", value)
    }
}
