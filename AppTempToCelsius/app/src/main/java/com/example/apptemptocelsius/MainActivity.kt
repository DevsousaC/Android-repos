package com.example.apptemptocelsius

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextCelsius = findViewById<EditText>(R.id.editTextCelsius)
        val buttonConverter = findViewById<Button>(R.id.buttonConverter)
        val textViewResultado = findViewById<TextView>(R.id.textViewResultado)

        buttonConverter.setOnClickListener {
            val celsius = editTextCelsius.text.toString().toDoubleOrNull() ?: 0.0
            val fahrenheit = (9 * celsius + 160) / 5
            textViewResultado.text = "%.2f °C = %.2f °F".format(celsius, fahrenheit)
        }
    }
}
