package com.example.controlmedidores.modelo

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.controlmedidores.R

enum class TipoMedidor(
    @StringRes val etiquetaResId: Int,
    @DrawableRes val iconoResId: Int,
    val unidad: String
) {
    AGUA(
        etiquetaResId = R.string.servicio_agua,
        iconoResId = R.drawable.icono_servicio_agua,
        unidad = "m³"
    ),
    LUZ(
        etiquetaResId = R.string.servicio_luz,
        iconoResId = R.drawable.icono_servicio_luz,
        unidad = "kWh"
    ),
    GAS(
        etiquetaResId = R.string.servicio_gas,
        iconoResId = R.drawable.icono_servicio_gas,
        unidad = "m³"
    );

    companion object {
        fun desdeNombre(nombre: String?): TipoMedidor {
            return entries.find { it.name.equals(nombre, ignoreCase = true) } ?: AGUA
        }
    }
}