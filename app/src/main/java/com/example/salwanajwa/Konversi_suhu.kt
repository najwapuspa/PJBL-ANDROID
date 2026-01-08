package com.example.salwanajwa

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Konversi_suhu : AppCompatActivity() {

    private lateinit var etInputSuhu: EditText
    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var btnConvert: Button
    private lateinit var tvResult: TextView

    private val suhuUnits = arrayOf("Celcius", "Fahrenheit", "Kelvin", "Reamur")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_konversi_suhu)

        // Views
        etInputSuhu = findViewById(R.id.et_input_suhu)
        spinnerFrom = findViewById(R.id.spinner_from)
        spinnerTo = findViewById(R.id.spinner_to)
        btnConvert = findViewById(R.id.btn_convert)
        tvResult = findViewById(R.id.tv_result)

        setupSpinners()

        btnConvert.setOnClickListener {
            konversiSuhu()
        }
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            suhuUnits
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        spinnerFrom.setSelection(0)
        spinnerTo.setSelection(1)
    }

    private fun konversiSuhu() {
        val inputText = etInputSuhu.text.toString()

        if (inputText.isEmpty()) {
            Toast.makeText(this, "Masukkan nilai suhu terlebih dahulu!", Toast.LENGTH_SHORT).show()
            return
        }

        val inputValue = inputText.toDoubleOrNull()
        if (inputValue == null) {
            Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show()
            return
        }

        val fromUnit = spinnerFrom.selectedItem.toString()
        val toUnit = spinnerTo.selectedItem.toString()

        if (fromUnit == toUnit) {
            tvResult.text = String.format("%.2f %s", inputValue, toUnit)
            return
        }

        // Konversi ke Celcius
        val celcius = when (fromUnit) {
            "Celcius" -> inputValue
            "Fahrenheit" -> (inputValue - 32) * 5 / 9
            "Kelvin" -> inputValue - 273.15
            "Reamur" -> inputValue * 5 / 4
            else -> inputValue
        }

        // Konversi ke satuan tujuan
        val result = when (toUnit) {
            "Celcius" -> celcius
            "Fahrenheit" -> (celcius * 9 / 5) + 32
            "Kelvin" -> celcius + 273.15
            "Reamur" -> celcius * 4 / 5
            else -> celcius
        }

        tvResult.text = String.format("%.2f %s", result, toUnit)
    }
}