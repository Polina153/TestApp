package com.example.testapp

enum class InputError {
    EMPTY_BILL,
    INVALID_BILL,
    EMPTY_PERCENT,
    INVALID_PERCENT
}

sealed interface ValidationResult {
    data class Success(val bill: Double, val percent: Int) : ValidationResult
    data class Failure(val error: InputError) : ValidationResult
}

object InputValidator {

    const val MAX_PERCENT = 100

    fun validate(billText: String, percentText: String): ValidationResult {
        val billTrimmed = billText.trim()
        if (billTrimmed.isEmpty()) {
            return ValidationResult.Failure(InputError.EMPTY_BILL)
        }

        val bill = billTrimmed.replace(',', '.').toDoubleOrNull()
        if (bill == null || !bill.isFinite() || bill <= 0.0) {
            return ValidationResult.Failure(InputError.INVALID_BILL)
        }

        val percentTrimmed = percentText.trim()
        if (percentTrimmed.isEmpty()) {
            return ValidationResult.Failure(InputError.EMPTY_PERCENT)
        }

        val percent = percentTrimmed.toIntOrNull()
        if (percent == null || percent !in 0..MAX_PERCENT) {
            return ValidationResult.Failure(InputError.INVALID_PERCENT)
        }

        return ValidationResult.Success(bill, percent)
    }
}
