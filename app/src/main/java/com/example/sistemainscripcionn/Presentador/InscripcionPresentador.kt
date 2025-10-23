package com.example.inscripcionapp

import com.example.sistemainscripcionn.Modelo.InscripcionModelo

class InscripcionPresentador(
    private val vista: InscripcionContrato.Vista,
    private val modelo: InscripcionContrato.Modelo= InscripcionModelo()
) : InscripcionContrato.Presentador {

    override fun onButtonClick() {
        val nombre = vista.obtenerNombre().trim()
        val matricula = vista.obtenerMatricula().trim()
        val carrera = vista.obtenerCarrera()
        val promedio = vista.obtenerPromedio()

        if (modelo.validaDatos(nombre, matricula, carrera, promedio)) {
            vista.mostrarError("Por favor, completa todos los campos correctamente")
            return
        }

        val monto = modelo.calcularMonto(promedio)
        vista.mostrarResultado(nombre, carrera, promedio, monto)
    }
}