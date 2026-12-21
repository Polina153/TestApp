package com.example.testapp
import org.junit.Assert.assertEquals
import org.junit.Test

class InputValidatorTest {

    private fun errorOf(bill: String, percent: String): InputError? {
        val result = InputValidator.validate(bill, percent)
        return (result as? ValidationResult.Failure)?.error
    }

    @Test
    fun validate_validInput_returnsSuccess() {
        val result = InputValidator.validate("100", "10")

        assertEquals(ValidationResult.Success(100.0, 10), result)
    }

    @Test
    fun validate_commaAsDecimalSeparator_isAccepted() {
        val result = InputValidator.validate("100,5", "10")

        assertEquals(ValidationResult.Success(100.5, 10), result)
    }

    @Test
    fun validate_emptyBill_returnsEmptyBillError() {
        assertEquals(InputError.EMPTY_BILL, errorOf("", "10"))
    }

    @Test
    fun validate_blankBill_returnsEmptyBillError() {
        assertEquals(InputError.EMPTY_BILL, errorOf("   ", "10"))
    }

    @Test
    fun validate_nonNumericBill_returnsInvalidBillError() {
        assertEquals(InputError.INVALID_BILL, errorOf("abc", "10"))
    }

    @Test
    fun validate_zeroOrNegativeBill_returnsInvalidBillError() {
        assertEquals(InputError.INVALID_BILL, errorOf("0", "10"))
        assertEquals(InputError.INVALID_BILL, errorOf("-5", "10"))
    }

    @Test
    fun validate_nanAndInfinityBill_returnsInvalidBillError() {
        assertEquals(InputError.INVALID_BILL, errorOf("NaN", "10"))
        assertEquals(InputError.INVALID_BILL, errorOf("Infinity", "10"))
    }

    @Test
    fun validate_emptyPercent_returnsEmptyPercentError() {
        assertEquals(InputError.EMPTY_PERCENT, errorOf("100", ""))
    }

    @Test
    fun validate_percentOutOfRange_returnsInvalidPercentError() {
        assertEquals(InputError.INVALID_PERCENT, errorOf("100", "101"))
        assertEquals(InputError.INVALID_PERCENT, errorOf("100", "-1"))
        assertEquals(InputError.INVALID_PERCENT, errorOf("100", "5.5"))
    }

    @Test
    fun validate_percentBoundaries_areAccepted() {
        assertEquals(null, errorOf("100", "0"))
        assertEquals(null, errorOf("100", "100"))
    }
}
