package com.example.salwanajwa

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class kalkulator : AppCompatActivity() {

    private lateinit var tvDisplay: TextView

    private var currentNumber = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kalkulator)

        tvDisplay = findViewById(R.id.tvDisplay)

        // Tombol angka
        val btn0: Button = findViewById(R.id.btn0)
        val btn1: Button = findViewById(R.id.btn1)
        val btn2: Button = findViewById(R.id.btn2)
        val btn3: Button = findViewById(R.id.btn3)
        val btn4: Button = findViewById(R.id.btn4)
        val btn5: Button = findViewById(R.id.btn5)
        val btn6: Button = findViewById(R.id.btn6)
        val btn7: Button = findViewById(R.id.btn7)
        val btn8: Button = findViewById(R.id.btn8)
        val btn9: Button = findViewById(R.id.btn9)

        // Tombol operator
        val btnPlus: Button = findViewById(R.id.btnPlus)
        val btnMinus: Button = findViewById(R.id.btnMinus)
        val btnMultiply: Button = findViewById(R.id.btnMultiply)
        val btnDivide: Button = findViewById(R.id.btnDivide)
        val btnEquals: Button = findViewById(R.id.btnEquals)

        // Tombol fungsi
        val btnAC: Button = findViewById(R.id.btnAC)
        val btnPlusMinus: Button = findViewById(R.id.btnPlusMinus)
        val btnPercent: Button = findViewById(R.id.btnPercent)
        val btnDot: Button = findViewById(R.id.btnDot)
        val btnIcon: Button = findViewById(R.id.btnIcon)

        // Set listener untuk angka
        val numberButtons = listOf(btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9)
        numberButtons.forEach { button ->
            button.setOnClickListener {
                onNumberClick(button.text.toString())
            }
        }

        // Set listener untuk operator
        btnPlus.setOnClickListener { onOperatorClick("+") }
        btnMinus.setOnClickListener { onOperatorClick("-") }
        btnMultiply.setOnClickListener { onOperatorClick("×") }
        btnDivide.setOnClickListener { onOperatorClick("÷") }

        // Tombol sama dengan
        btnEquals.setOnClickListener { onEqualsClick() }

        // Tombol AC (All Clear)
        btnAC.setOnClickListener { onClearClick() }

        // Tombol +/- (ganti tanda)
        btnPlusMinus.setOnClickListener { onPlusMinusClick() }

        // Tombol persen
        btnPercent.setOnClickListener { onPercentClick() }

        // Tombol titik desimal
        btnDot.setOnClickListener { onDotClick() }

        // Tombol icon (bisa untuk settings atau exit)
        btnIcon.setOnClickListener { onIconClick() }
    }

    private fun onNumberClick(number: String) {
        if (isNewOperation) {
            currentNumber = number
            isNewOperation = false
        } else {
            currentNumber += number
        }
        updateDisplay(currentNumber)
    }

    private fun onOperatorClick(op: String) {
        if (currentNumber.isNotEmpty()) {
            if (operator.isNotEmpty()) {
                onEqualsClick()
            }
            firstNumber = currentNumber.toDouble()
            operator = op
            isNewOperation = true
        }
    }

    private fun onEqualsClick() {
        if (operator.isNotEmpty() && currentNumber.isNotEmpty()) {
            val secondNumber = currentNumber.toDouble()
            val result = when (operator) {
                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "×" -> firstNumber * secondNumber
                "÷" -> {
                    if (secondNumber != 0.0) {
                        firstNumber / secondNumber
                    } else {
                        updateDisplay("Error")
                        return
                    }
                }

                else -> 0.0
            }

            currentNumber = if (result % 1.0 == 0.0) {
                result.toInt().toString()
            } else {
                result.toString()
            }

            updateDisplay(currentNumber)
            operator = ""
            isNewOperation = true
        }
    }

    private fun onClearClick() {
        currentNumber = ""
        operator = ""
        firstNumber = 0.0
        isNewOperation = true
        updateDisplay("0")
    }

    private fun onPlusMinusClick() {
        if (currentNumber.isNotEmpty() && currentNumber != "0") {
            currentNumber = if (currentNumber.startsWith("-")) {
                currentNumber.substring(1)
            } else {
                "-$currentNumber"
            }
            updateDisplay(currentNumber)
        }
    }

    private fun onPercentClick() {
        if (currentNumber.isNotEmpty()) {
            val number = currentNumber.toDouble()
            val result = number / 100
            currentNumber = result.toString()
            updateDisplay(currentNumber)
        }
    }

    private fun onDotClick() {
        if (isNewOperation) {
            currentNumber = "0."
            isNewOperation = false
        } else if (!currentNumber.contains(".")) {
            currentNumber += "."
        }
        updateDisplay(currentNumber)
    }

    private fun onIconClick() {
        // Bisa digunakan untuk membuka settings atau exit dialog
        // Pastikan file dialog_exit.xml sudah dibuat di res/layout/
        exit()

    }

    private fun updateDisplay(text: String) {
        tvDisplay.text = text

    }
}