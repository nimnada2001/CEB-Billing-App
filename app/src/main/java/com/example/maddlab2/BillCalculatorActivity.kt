package com.example.maddlab2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import java.util.Locale

class BillCalculatorActivity : AppCompatActivity() {
    private val fixedCharge = 150.0
    private val unitCost    = 29.0
    private val vatRate     = 0.15

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bill_calculator)

        val txtUnits = findViewById<EditText>(R.id.txtUnits)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val txtBillResult = findViewById<TextView>(R.id.txtBillResult)

        btnCalculate.setOnClickListener {
            val units = txtUnits.text?.toString()?.trim()?.toDoubleOrNull()
            if (units == null || units < 0) {
                Toast.makeText(this, "Please enter a valid non-negative number of units.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val subtotal = fixedCharge + (units * unitCost)
            val total = subtotal * (1.0 + vatRate)

            txtBillResult.text = "Rs " + String.format(Locale.US, "%,.2f", total)
        }
    }
}