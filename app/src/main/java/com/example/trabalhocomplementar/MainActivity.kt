package com.example.trabalhocomplementar

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.dashboard)



        val etLargA = findViewById<EditText>(R.id.etLarguraA)
        val etLargB = findViewById<EditText>(R.id.etLarguraB)
        val etAltA = findViewById<EditText>(R.id.etAlturaA)
        val etAltB = findViewById<EditText>(R.id.etAlturaB)
        val tvPerimetro = findViewById<TextView>(R.id.tvPerimetro)
        val tvArea = findViewById<TextView>(R.id.tvArea)
        val btnCalcularGeometria = findViewById<Button>(R.id.btnCalcularGeometria)

        val etTempo = findViewById<EditText>(R.id.etTempoGasto)
        val etVelocidade = findViewById<EditText>(R.id.etMediaVelocidade)
        val etMediaConsumo = findViewById<EditText>(R.id.etMediaConsumo)
        val tvLitros = findViewById<TextView>(R.id.tvLitrosUsados)
        val btnCalcularCombustivel = findViewById<Button>(R.id.btnCalcularCombustivel)


        btnCalcularGeometria.setOnClickListener {
            val larg = etLargA.text.toString().toDoubleOrNull() ?: 0.0
            val alt = etAltA.text.toString().toDoubleOrNull() ?: 0.0


            val area = larg * alt


            val perimetro = 2 * (larg + alt)


            tvArea.text = String.format("%.0f", area)
            tvPerimetro.text = String.format("%.0f", perimetro)
        }


        btnCalcularCombustivel.setOnClickListener {
            val tempo = etTempo.text.toString().toDoubleOrNull() ?: 0.0
            val vel = etVelocidade.text.toString().toDoubleOrNull() ?: 0.0
            val mediaKm = etMediaConsumo.text.toString().toDoubleOrNull() ?: 1.0


            val distancia = tempo * vel


            val litros = distancia / mediaKm


            tvLitros.text = String.format("%.2f", litros)
        }
    }
}