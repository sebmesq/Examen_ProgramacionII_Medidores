package com.example.controlmedidores.vistamodelo

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.controlmedidores.datos.BaseDatosMedidores
import com.example.controlmedidores.modelo.RegistroMedicion
import com.example.controlmedidores.modelo.TipoMedidor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class EstadoMedicionesUi(
    val mediciones: List<RegistroMedicion> = emptyList(),
    val tipoSeleccionado: TipoMedidor = TipoMedidor.AGUA,
    val lecturaTexto: String = "",
    val fechaTexto: String = fechaHoy(),
    val errorLectura: Boolean = false,
    val errorFecha: Boolean = false,
    val guardadoExitoso: Boolean = false
) {
    companion object {
        fun fechaHoy(): String {
            return SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
        }
    }
}

class MedicionesViewModel(aplicacion: Application) : AndroidViewModel(aplicacion) {

    private val baseDatos = BaseDatosMedidores(aplicacion)

    private val _estadoUi = MutableStateFlow(EstadoMedicionesUi())
    val estadoUi: StateFlow<EstadoMedicionesUi> = _estadoUi.asStateFlow()

    init {
        cargarMediciones()
    }

    fun cargarMediciones() {
        viewModelScope.launch {
            val lista = withContext(Dispatchers.IO) {
                baseDatos.obtenerMediciones()
            }
            _estadoUi.update { actual ->
                actual.copy(mediciones = lista)
            }
        }
    }

    fun seleccionarTipo(tipo: TipoMedidor) {
        _estadoUi.update { actual ->
            actual.copy(tipoSeleccionado = tipo)
        }
    }

    fun actualizarLectura(nuevaLectura: String) {
        _estadoUi.update { actual ->
            actual.copy(
                lecturaTexto = nuevaLectura,
                errorLectura = false
            )
        }
    }

    fun actualizarFecha(nuevaFecha: String) {
        _estadoUi.update { actual ->
            actual.copy(
                fechaTexto = nuevaFecha,
                errorFecha = false
            )
        }
    }

    fun limpiarEstadoGuardado() {
        _estadoUi.update { actual ->
            actual.copy(
                guardadoExitoso = false,
                errorLectura = false,
                errorFecha = false,
                lecturaTexto = "",
                fechaTexto = EstadoMedicionesUi.fechaHoy()
            )
        }
    }

    fun guardarMedicion() {
        val actual = _estadoUi.value
        val lecturaLimpia = actual.lecturaTexto.replace(",", ".").trim()
        val lecturaValor = lecturaLimpia.toDoubleOrNull()
        val fechaLimpia = actual.fechaTexto.trim()

        val sinLecturaValida = lecturaLimpia.isEmpty() || lecturaValor == null || lecturaValor <= 0.0
        val sinFechaValida = fechaLimpia.isEmpty()

        if (sinLecturaValida || sinFechaValida) {
            _estadoUi.update {
                it.copy(
                    errorLectura = sinLecturaValida,
                    errorFecha = sinFechaValida,
                    guardadoExitoso = false
                )
            }
            return
        }

        viewModelScope.launch {
            val idInsertado = withContext(Dispatchers.IO) {
                baseDatos.insertarMedicion(
                    tipoMedidor = actual.tipoSeleccionado,
                    lectura = lecturaValor,
                    fechaLectura = fechaLimpia
                )
            }

            if (idInsertado != -1L) {
                val listaActualizada = withContext(Dispatchers.IO) {
                    baseDatos.obtenerMediciones()
                }
                _estadoUi.update {
                    it.copy(
                        mediciones = listaActualizada,
                        lecturaTexto = "",
                        fechaTexto = EstadoMedicionesUi.fechaHoy(),
                        errorLectura = false,
                        errorFecha = false,
                        guardadoExitoso = true
                    )
                }
            }
        }
    }
}