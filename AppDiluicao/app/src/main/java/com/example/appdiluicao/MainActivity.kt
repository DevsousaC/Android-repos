package com.example.appdiluicao

import android.os.Bundle
import android.provider.Settings.Global.getString
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    private lateinit var etC1: EditText
    private lateinit var etV1: EditText
    private lateinit var etC2: EditText
    private lateinit var btnCalcular: Button
    private lateinit var cardResultado: CardView
    private lateinit var tvResultado: TextView
    private lateinit var tvExplicacao: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etC1 = findViewById(R.id.etC1)
        etV1 = findViewById(R.id.etV1)
        etC2 = findViewById(R.id.etC2)
        btnCalcular = findViewById(R.id.btnCalcular)
        cardResultado = findViewById(R.id.cardResultado)
        tvResultado = findViewById(R.id.tvResultado)
        tvExplicacao = findViewById(R.id.tvExplicacao)

        btnCalcular.setOnClickListener {
            calcularV2()
        }
    }

    private fun calcularV2() {
        val c1 = etC1.text.toString().toDoubleOrNull()
        val v1 = etV1.text.toString().toDoubleOrNull()
        val c2 = etC2.text.toString().toDoubleOrNull()

        if (c1 == null || v1 == null || c2 == null) {
            Toast.makeText(this, getString(R.string.erro_campos_vazios), Toast.LENGTH_SHORT).show()
            cardResultado.visibility = View.GONE
            return
        }

        if (c1 <= 0.0 || v1 <= 0.0 || c2 <= 0.0) {
            Toast.makeText(this, getString(R.string.erro_valores_negativos), Toast.LENGTH_SHORT).show()
            cardResultado.visibility = View.GONE
            return
        }

        if (c2 == 0.0) {
            Toast.makeText(this, getString(R.string.erro_c2_zero), Toast.LENGTH_SHORT).show()
            cardResultado.visibility = View.GONE
            return
        }

        // C1 * V1 = C2 * V2  →  V2 = (C1 * V1) / C2
        val v2 = (c1 * v1) / c2

        tvResultado.text = String.format("%.2f mL", v2)
        tvExplicacao.text = String.format(
            "(%.2f × %.2f) ÷ %.2f = %.2f mL",
            c1, v1, c2, v2
        )
        cardResultado.visibility = View.VISIBLE
    }
}
