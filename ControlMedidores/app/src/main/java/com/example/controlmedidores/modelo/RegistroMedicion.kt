package com.example.controlmedidores.modelo

data class RegistroMedicion(
    val id: Long = 0L,
    val tipoMedidor: TipoMedidor,
    val lectura: Double,
    val fechaLectura: String
)