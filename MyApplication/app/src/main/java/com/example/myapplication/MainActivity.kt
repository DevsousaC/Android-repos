package com.example.appdiluicao

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etC1        = findViewById<EditText>(R.id.etC1)
        val etV1        = findViewById<EditText>(R.id.etV1)
        val etC2        = findViewById<EditText>(R.id.etC2)
        val etV2        = findViewById<EditText>(R.id.etV2)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            val c1Str = etC1.text.toString()
            val v1Str = etV1.text.toString()
            val c2Str = etC2.text.toString()
            val v2Str = etV2.text.toString()

            if (c1Str.isEmpty() || v1Str.isEmpty() || c2Str.isEmpty() || v2Str.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos! Use 0 para a incógnita.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val c1 = c1Str.toDouble()
            val v1 = v1Str.toDouble()
            val c2 = c2Str.toDouble()
            val v2 = v2Str.toDouble()

            when {
                c1 == 0.0 -> {
                    if (v1 == 0.0) { Toast.makeText(this, "V1 não pode ser zero!", Toast.LENGTH_SHORT).show(); return@setOnClickListener }
                    tvResultado.text = "C1 = ${"%.4f".format(c2 * v2 / v1)} mol/L"
                }
                v1 == 0.0 -> {
                    if (c1 == 0.0) { Toast.makeText(this, "C1 não pode ser zero!", Toast.LENGTH_SHORT).show(); return@setOnClickListener }
                    tvResultado.text = "V1 = ${"%.4f".format(c2 * v2 / c1)} L"
                }
                c2 == 0.0 -> {
                    if (v2 == 0.0) { Toast.makeText(this, "V2 não pode ser zero!", Toast.LENGTH_SHORT).show(); return@setOnClickListener }
                    tvResultado.text = "C2 = ${"%.4f".format(c1 * v1 / v2)} mol/L"
                }
                v2 == 0.0 -> {
                    if (c2 == 0.0) { Toast.makeText(this, "C2 não pode ser zero!", Toast.LENGTH_SHORT).show(); return@setOnClickListener }
                    tvResultado.text = "V2 = ${"%.4f".format(c1 * v1 / c2)} L"
                }
                else -> Toast.makeText(this, "Digite 0 no campo que deseja calcular!", Toast.LENGTH_LONG).show()
            }
        }
    }
}