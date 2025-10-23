
package com.example.inscripcionapp

interface InscripcionContrato {

    interface Modelo {
        fun calcularMonto(promedio: Double): Double
        fun validaDatos(nombre: String, matricula: String, carrera: String, promedio: Double): Boolean
    }

    interface Vista {
        fun mostrarError(msg: String)
        fun mostrarResultado(nombre: String, carrera: String, promedio: Double, monto: Double)
        fun obtenerNombre(): String
        fun obtenerMatricula(): String
        fun obtenerCarrera(): String
        fun obtenerPromedio(): Double
        fun configurarSpinner()
    }

    interface Presentador {
        fun onButtonClick()
    }
}