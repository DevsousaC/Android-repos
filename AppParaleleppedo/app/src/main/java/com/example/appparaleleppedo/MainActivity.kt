package com.example.appparaleleppedo

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextA: EditText = findViewById(R.id.editTextA)
        val editTextB: EditText = findViewById(R.id.editTextB)
        val editTextC: EditText = findViewById(R.id.editTextC)
        val buttonCalcular: Button = findViewById(R.id.buttonCalcular)
        val textViewResultado: TextView = findViewById(R.id.textViewResultado)

        buttonCalcular.setOnClickListener {
            val a = editTextA.text.toString().toDoubleOrNull() ?: 0.0
            val b = editTextB.text.toString().toDoubleOrNull() ?: 0.0
            val c = editTextC.text.toString().toDoubleOrNull() ?: 0.0

            val volume = a * b * c
            textViewResultado.text = "Volume = $volume"
        }
    }
}
