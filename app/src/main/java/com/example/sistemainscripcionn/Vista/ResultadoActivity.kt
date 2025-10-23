package com.example.inscripcionapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcionapp.R

class ResultadoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val tvNombre = findViewById<TextView>(R.id.tvNombre)
        val tvCarrera = findViewById<TextView>(R.id.tvCarrera)
        val tvPromedio = findViewById<TextView>(R.id.tvPromedio)
        val tvMonto = findViewById<TextView>(R.id.tvMonto)

        val nombre = intent.getStringExtra("nombre") ?: ""
        val carrera = intent.getStringExtra("carrera") ?: ""
        val promedio = intent.getDoubleExtra("promedio", 0.0)
        val monto = intent.getDoubleExtra("monto", 0.0)

        tvNombre.text = nombre
        tvCarrera.text = carrera
        tvPromedio.text = String.format("%.2f", promedio)
        tvMonto.text = String.format("%.2f", monto)
    }
}