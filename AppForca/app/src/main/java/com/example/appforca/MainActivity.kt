package com.example.appforca

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextMassa: EditText
    private lateinit var editTextAceleracao: EditText
    private lateinit var buttonCalcular: Button
    private lateinit var textViewResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextMassa = findViewById(R.id.editTextMassa)
        editTextAceleracao = findViewById(R.id.editTextAceleracao)
        buttonCalcular = findViewById(R.id.buttonCalcular)
        textViewResultado = findViewById(R.id.textViewResultado)

        buttonCalcular.setOnClickListener {
            val massa = editTextMassa.text.toString().toDoubleOrNull() ?: 0.0
            val aceleracao = editTextAceleracao.text.toString().toDoubleOrNull() ?: 0.0
            val forca = massa * aceleracao
            textViewResultado.text = "Força = $forca N"
        }
    }
}
