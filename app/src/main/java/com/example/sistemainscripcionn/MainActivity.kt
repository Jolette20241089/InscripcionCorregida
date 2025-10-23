package com.example.inscripcionapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcionapp.R
import InscripcionContrato


class MainActivity : AppCompatActivity(), InscripcionContrato.Vista {

    private lateinit var presentador: InscripcionPresentador
    private lateinit var etNombre: EditText
    private lateinit var etMatricula: EditText
    private lateinit var etPromedio: EditText
    private lateinit var spnOpcion: Spinner
    private lateinit var btnIr: Button

    private val carreras = arrayOf("Ingeniería en TIC", "ING.Civil", "Contabilidad")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        etNombre = findViewById(R.id.etNombre)
        etMatricula = findViewById(R.id.etMatricula)
        etPromedio= findViewById(R.id.etPromedio)
        spnOpcion = findViewById(R.id.spnOpcion)
        btnIr = findViewById(R.id.btnIr)

        presentador = InscripcionPresentador(this)
        configurarSpinner()

        btnIr.setOnClickListener {
            presentador.onButtonClick()
        }
    }

    override fun configurarSpinner() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, carreras)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnOpcion.adapter = adapter
    }

    override fun obtenerNombre(): String = etNombre.text.toString()
    override fun obtenerMatricula(): String = etMatricula.text.toString()
    override fun obtenerCarrera(): String = spnOpcion.selectedItem?.toString() ?: ""
    override fun obtenerPromedio(): Double {
        return try {
            etPromedio.text.toString().toDoubleOrNull() ?: 0.0
        } catch (e: NumberFormatException) {
            0.0
        }
    }

    override fun mostrarError(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }

    override fun mostrarResultado(nombre: String, carrera: String, promedio: Double, monto: Double) {
        val intent = Intent(this, ResultadoActivity::class.java).apply {
            putExtra("nombre", nombre)
            putExtra("carrera", carrera)
            putExtra("promedio", promedio)
            putExtra("monto", monto)
        }
        startActivity(intent)
    }
}