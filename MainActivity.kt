
package com.example.temperatureconverter

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import  com.example.temperatureconverter.R

class MainActivity : AppCompatActivity() {

    private lateinit var etTemperature: EditText
    private lateinit var rgUnitSelector: RadioGroup
    private lateinit var btnConvert: Button
    private lateinit var btnReset: Button
    private lateinit var tvResultCelsius: TextView
    private lateinit var tvResultFahrenheit: TextView
    private lateinit var tvResultKelvin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        bindViews()
        setupListeners()
    }

    private fun bindViews() {
        etTemperature      = findViewById(R.id.etTemperature)
        rgUnitSelector     = findViewById(R.id.rgUnitSelector)
        btnConvert         = findViewById(R.id.btnConvert)
        btnReset           = findViewById(R.id.btnReset)
        tvResultCelsius    = findViewById(R.id.tvResultCelsius)
        tvResultFahrenheit = findViewById(R.id.tvResultFahrenheit)
        tvResultKelvin     = findViewById(R.id.tvResultKelvin)
    }

    private fun setupListeners() {
        btnConvert.setOnClickListener { handleConvert() }
        btnReset.setOnClickListener   { handleReset()   }
    }

    private fun handleConvert() {
        val input = etTemperature.text.toString().trim()

        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter a temperature value", Toast.LENGTH_SHORT).show()
            return
        }

        val value = input.toDoubleOrNull()
        if (value == null) {
            Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_SHORT).show()
            return
        }

        val (celsius, fahrenheit, kelvin) = when (rgUnitSelector.checkedRadioButtonId) {
            R.id.rbCelsius    -> convertFromCelsius(value)
            R.id.rbFahrenheit -> convertFromFahrenheit(value)
            R.id.rbKelvin     -> convertFromKelvin(value)
            else -> {
                Toast.makeText(this, "Please select a unit", Toast.LENGTH_SHORT).show()
                return
            }
        }

        tvResultCelsius.text    = "Celsius:       %.2f °C".format(celsius)
        tvResultFahrenheit.text = "Fahrenheit:  %.2f °F".format(fahrenheit)
        tvResultKelvin.text     = "Kelvin:          %.2f K".format(kelvin)
    }

    private fun handleReset() {
        etTemperature.text.clear()
        rgUnitSelector.check(R.id.rbCelsius)
        tvResultCelsius.text    = getString(R.string.result_placeholder)
        tvResultFahrenheit.text = ""
        tvResultKelvin.text     = ""
    }

    private fun convertFromCelsius(c: Double): Triple<Double, Double, Double> {
        val f = (c * 9.0 / 5.0) + 32.0
        val k = c + 273.15
        return Triple(c, f, k)
    }

    private fun convertFromFahrenheit(f: Double): Triple<Double, Double, Double> {
        val c = (f - 32.0) * 5.0 / 9.0
        val k = c + 273.15
        return Triple(c, f, k)
    }

    private fun convertFromKelvin(k: Double): Triple<Double, Double, Double> {
        val c = k - 273.15
        val f = (c * 9.0 / 5.0) + 32.0
        return Triple(c, f, k)
    }
}
