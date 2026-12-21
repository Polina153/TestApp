package com.example.testapp

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.CoreMatchers.containsString
import org.hamcrest.CoreMatchers.not
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    private fun typeBill(text: String) {
        onView(withId(R.id.billEditText)).perform(typeText(text), closeSoftKeyboard())
    }

    private fun typePercent(text: String) {
        onView(withId(R.id.percentEditText)).perform(typeText(text), closeSoftKeyboard())
    }

    private fun clickCalculate() {
        onView(withId(R.id.calculateButton)).perform(click())
    }

    @Test
    fun initialState_errorAndResultAreHidden() {
        onView(withId(R.id.errorTextView)).check(matches(not(isDisplayed())))
        onView(withId(R.id.tipTextView)).check(matches(not(isDisplayed())))
        onView(withId(R.id.totalTextView)).check(matches(not(isDisplayed())))
    }

    @Test
    fun emptyBill_showsEmptyBillError() {
        typePercent("10")
        clickCalculate()

        onView(withId(R.id.errorTextView))
            .check(matches(isDisplayed()))
            .check(matches(withText(R.string.error_empty_bill)))
    }

    @Test
    fun percentOutOfRange_showsInvalidPercentError() {
        typeBill("100")
        typePercent("150")
        clickCalculate()

        onView(withId(R.id.errorTextView))
            .check(matches(withText(R.string.error_invalid_percent)))
    }

    @Test
    fun validInput_showsTipAndTotal() {
        typeBill("100")
        typePercent("10")
        clickCalculate()

        onView(withId(R.id.tipTextView))
            .check(matches(isDisplayed()))
            .check(matches(withText(containsString("10.00"))))

        onView(withId(R.id.totalTextView))
            .check(matches(isDisplayed()))
            .check(matches(withText(containsString("110.00"))))
    }

    @Test
    fun validInputAfterError_hidesError() {
        clickCalculate()
        onView(withId(R.id.errorTextView)).check(matches(isDisplayed()))

        typeBill("100")
        typePercent("10")
        clickCalculate()

        onView(withId(R.id.errorTextView)).check(matches(not(isDisplayed())))
    }

    @Test
    fun reset_clearsFieldsAndHidesResult() {
        typeBill("100")
        typePercent("10")
        clickCalculate()

        onView(withId(R.id.resetButton)).perform(click())

        onView(withId(R.id.billEditText)).check(matches(withText("")))
        onView(withId(R.id.percentEditText)).check(matches(withText("")))
        onView(withId(R.id.tipTextView)).check(matches(not(isDisplayed())))
        onView(withId(R.id.totalTextView)).check(matches(not(isDisplayed())))
    }
}
