package com.example.apptorricelli

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etV0: EditText = findViewById(R.id.etV0)
        val etA: EditText = findViewById(R.id.etA)
        val etDs: EditText = findViewById(R.id.etDs)
        val btnCalcular: Button = findViewById(R.id.btnCalcular)
        val tvResultado: TextView = findViewById(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            val v0Str = etV0.text.toString().replace(",", ".")
            val aStr = etA.text.toString().replace(",", ".")
            val dsStr = etDs.text.toString().replace(",", ".")

            if (v0Str.isEmpty() || aStr.isEmpty() || dsStr.isEmpty()) {
                tvResultado.setTextColor(Color.parseColor("#B71C1C"))
                tvResultado.text = "Preencha todos os campos."
                return@setOnClickListener
            }

            val v0 = v0Str.toDoubleOrNull()
            val a = aStr.toDoubleOrNull()
            val ds = dsStr.toDoubleOrNull()

            if (v0 == null || a == null || ds == null) {
                tvResultado.setTextColor(Color.parseColor("#B71C1C"))
                tvResultado.text = "Valores inválidos. Use números decimais."
                return@setOnClickListener
            }

            // v² = v₀² + 2 · a · Δs
            val vQuadrado = Math.pow(v0, 2.0) + 2.0 * a * ds

            if (vQuadrado < 0) {
                tvResultado.setTextColor(Color.parseColor("#B71C1C"))
                tvResultado.text = "Sem solução real.\nv² = %.2f m²/s² (negativo)".format(vQuadrado)
                return@setOnClickListener
            }

            val v = Math.sqrt(vQuadrado)

            tvResultado.setTextColor(Color.parseColor("#1B5E20"))
            tvResultado.text = "v² = %.2f m²/s²\nv = %.2f m/s".format(vQuadrado, v)
        }
    }
}
