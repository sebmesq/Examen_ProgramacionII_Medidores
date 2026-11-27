package com.example.controlmedidores.interfaz.pantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.controlmedidores.R
import com.example.controlmedidores.modelo.TipoMedidor
import com.example.controlmedidores.vistamodelo.EstadoMedicionesUi

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PantallaFormularioMedicion(
    estadoUi: EstadoMedicionesUi,
    alSeleccionarTipo: (TipoMedidor) -> Unit,
    alCambiarLectura: (String) -> Unit,
    alCambiarFecha: (String) -> Unit,
    alGuardar: () -> Unit,
    alVolver: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(id = R.string.titulo_formulario),
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = alVolver) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(id = R.string.titulo_listado)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingInterno ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = stringResource(id = R.string.etiqueta_tipo_medidor),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TipoMedidor.entries.forEach { tipo ->
                    val seleccionado = estadoUi.tipoSeleccionado == tipo
                    val textoServicio = stringResource(id = tipo.etiquetaResId)
                    FilterChip(
                        selected = seleccionado,
                        onClick = { alSeleccionarTipo(tipo) },
                        label = { Text(text = textoServicio) },
                        leadingIcon = {
                            Icon(
                                painter = painterResource(id = tipo.iconoResId),
                                contentDescription = textoServicio,
                                tint = androidx.compose.ui.graphics.Color.Unspecified,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    )
                }
            }

            OutlinedTextField(
                value = estadoUi.lecturaTexto,
                onValueChange = alCambiarLectura,
                label = {
                    Text(
                        text = "${stringResource(id = R.string.etiqueta_lectura)} (${estadoUi.tipoSeleccionado.unidad})"
                    )
                },
                isError = estadoUi.errorLectura,
                supportingText = {
                    if (estadoUi.errorLectura) {
                        Text(text = stringResource(id = R.string.error_lectura_vacia))
                    }
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = estadoUi.fechaTexto,
                onValueChange = alCambiarFecha,
                label = { Text(text = stringResource(id = R.string.etiqueta_fecha)) },
                placeholder = { Text(text = "25/11/2026") },
                isError = estadoUi.errorFecha,
                supportingText = {
                    if (estadoUi.errorFecha) {
                        Text(text = stringResource(id = R.string.error_fecha_vacia))
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = alGuardar,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(
                    text = stringResource(id = R.string.boton_guardar),
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}