package com.example.controlmedidores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.controlmedidores.interfaz.navegacion.NavegacionMedidores
import com.example.controlmedidores.ui.theme.ControlMedidoresTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ControlMedidoresTheme {
                NavegacionMedidores()
            }
        }
    }
}