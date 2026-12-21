package com.example.testapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var billEditText: EditText
    private lateinit var percentEditText: EditText
    private lateinit var errorTextView: TextView
    private lateinit var tipTextView: TextView
    private lateinit var totalTextView: TextView
    private lateinit var calculateButton: Button
    private lateinit var resetButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()

        calculateButton.setOnClickListener { calculate() }
        resetButton.setOnClickListener { reset() }
    }

    private fun initViews() {
        billEditText = findViewById(R.id.billEditText)
        percentEditText = findViewById(R.id.percentEditText)
        errorTextView = findViewById(R.id.errorTextView)
        tipTextView = findViewById(R.id.tipTextView)
        totalTextView = findViewById(R.id.totalTextView)
        calculateButton = findViewById(R.id.calculateButton)
        resetButton = findViewById(R.id.resetButton)
    }

    private fun calculate() {
        val result = InputValidator.validate(
            billText = billEditText.text.toString(),
            percentText = percentEditText.text.toString()
        )

        when (result) {
            is ValidationResult.Failure -> showError(result.error)
            is ValidationResult.Success -> showResult(result.bill, result.percent)
        }
    }

    private fun showError(error: InputError) {
        tipTextView.visibility = View.GONE
        totalTextView.visibility = View.GONE

        errorTextView.setText(error.toMessageRes())
        errorTextView.visibility = View.VISIBLE
    }

    private fun showResult(bill: Double, percent: Int) {
        val tip = TipCalculator.calculateTip(bill, percent)
        val total = TipCalculator.calculateTotal(bill, percent)

        errorTextView.visibility = View.GONE

        tipTextView.text = getString(R.string.tip_format, MoneyFormatter.format(tip))
        totalTextView.text = getString(R.string.total_format, MoneyFormatter.format(total))

        tipTextView.visibility = View.VISIBLE
        totalTextView.visibility = View.VISIBLE
    }

    private fun reset() {
        billEditText.text.clear()
        percentEditText.text.clear()

        errorTextView.visibility = View.GONE
        tipTextView.visibility = View.GONE
        totalTextView.visibility = View.GONE
    }

    @StringRes
    private fun InputError.toMessageRes(): Int = when (this) {
        InputError.EMPTY_BILL -> R.string.error_empty_bill
        InputError.INVALID_BILL -> R.string.error_invalid_bill
        InputError.EMPTY_PERCENT -> R.string.error_empty_percent
        InputError.INVALID_PERCENT -> R.string.error_invalid_percent
    }
}
