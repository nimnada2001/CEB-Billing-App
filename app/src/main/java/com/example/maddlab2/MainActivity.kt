package com.example.maddlab2

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // set layout directly

        // Find the button by its ID
        val btnOpenCalculator: Button = findViewById(R.id.btnOpenCalculator)

        // Set onClick listener
        btnOpenCalculator.setOnClickListener {
            startActivity(Intent(this, BillCalculatorActivity::class.java))
        }
    }
}