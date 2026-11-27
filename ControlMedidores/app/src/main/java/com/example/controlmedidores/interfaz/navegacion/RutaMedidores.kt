package com.example.controlmedidores.interfaz.navegacion

sealed class RutaMedidores(val ruta: String) {
    data object Listado : RutaMedidores("listado_mediciones")
    data object Formulario : RutaMedidores("formulario_medicion")
}