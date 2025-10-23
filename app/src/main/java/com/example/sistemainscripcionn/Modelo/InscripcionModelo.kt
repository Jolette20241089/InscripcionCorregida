package com.example.sistemainscripcionn.Modelo

import com.example.inscripcionapp.InscripcionContrato

class InscripcionModelo : InscripcionContrato.Modelo{
    private val montoBase = 5000.0

    override fun calcularMonto(promedio: Double): Double {
        val descuento = when {
            promedio >= 9.5 -> 0.40
            promedio >= 8.5 -> 0.20
            else -> 0.0
        }
        return montoBase * (1 - descuento)
    }

    override fun validaDatos(
        nombre: String,
        matricula: String,
        carrera: String,
        promedio: Double
    ): Boolean {
        return nombre.trim().isNotEmpty() &&
                matricula.trim().isNotEmpty() &&
                carrera.isNotEmpty() &&
                promedio > 0.0 && promedio <= 10.0
    }
}