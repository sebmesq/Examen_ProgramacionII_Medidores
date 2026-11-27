package com.example.controlmedidores.interfaz.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.controlmedidores.interfaz.pantallas.PantallaFormularioMedicion
import com.example.controlmedidores.interfaz.pantallas.PantallaListadoMediciones
import com.example.controlmedidores.vistamodelo.MedicionesViewModel

@Composable
fun NavegacionMedidores(
    modifier: Modifier = Modifier,
    controladorNavegacion: NavHostController = rememberNavController(),
    vistaModelo: MedicionesViewModel = viewModel()
) {
    val estadoUi by vistaModelo.estadoUi.collectAsStateWithLifecycle()

    NavHost(
        navController = controladorNavegacion,
        startDestination = RutaMedidores.Listado.ruta,
        modifier = modifier
    ) {
        composable(route = RutaMedidores.Listado.ruta) {
            PantallaListadoMediciones(
                mediciones = estadoUi.mediciones,
                alIrANuevaMedicion = {
                    vistaModelo.limpiarEstadoGuardado()
                    controladorNavegacion.navigate(RutaMedidores.Formulario.ruta)
                }
            )
        }
        composable(route = RutaMedidores.Formulario.ruta) {
            PantallaFormularioMedicion(
                estadoUi = estadoUi,
                alSeleccionarTipo = vistaModelo::seleccionarTipo,
                alCambiarLectura = vistaModelo::actualizarLectura,
                alCambiarFecha = vistaModelo::actualizarFecha,
                alGuardar = vistaModelo::guardarMedicion,
                alVolver = {
                    controladorNavegacion.popBackStack()
                }
            )
        }
    }
}