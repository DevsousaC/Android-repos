package com.example.appenergia

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etMassa = findViewById<EditText>(R.id.etMassa)
        val etVelocidade = findViewById<EditText>(R.id.etVelocidade)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            val massa = etMassa.text.toString().toDoubleOrNull() ?: 0.0
            val velocidade = etVelocidade.text.toString().toDoubleOrNull() ?: 0.0
            val energia = (massa * Math.pow(velocidade, 2.0)) / 2
            tvResultado.text = getString(R.string.resultado, energia)
        }
    }
}
