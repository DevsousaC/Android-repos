package com.example.myapplication2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etDistancia: EditText = findViewById(R.id.etDistancia)
        val etTempo: EditText = findViewById(R.id.etTempo)
        val btnCalcular: Button = findViewById(R.id.btnCalcular)
        val tvResultado: TextView = findViewById(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            val distancia = etDistancia.text.toString().toDoubleOrNull() ?: 0.0
            val tempo = etTempo.text.toString().toDoubleOrNull() ?: 0.0
            val velocidade = if (tempo != 0.0) distancia / tempo else 0.0
            tvResultado.text = "Resultado: $velocidade"
        }
    }
}
