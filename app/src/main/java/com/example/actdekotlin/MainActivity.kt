package com.example.actdekotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.example.actdekotlin.ui.theme.ActDeKotlinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ActDeKotlinTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    val nombre = "Alan"
                    var edad = 20

                    val materias = listOf(
                        "Backend 3",
                        "Frontend 2",
                        "Apps Moviles 1",
                        "Programacion Orientada a Pruebas",
                        "Programacion Funcional"
                    )

                    val resultadoEdad =
                        if (edad % 2 == 0) "La edad es par"
                        else "La edad es impar"

                    val precio = 50
                    val cantidad = 3
                    val total = precio * cantidad

                    val mensajeDescuento =
                        if (total > 100) {
                            val totalFinal = total - (total * 0.33)
                            "Se aplico descuento\nTotal final: $totalFinal"
                        } else {
                            "No aplica descuento"
                        }

                    Text(
                        text = "Hola soy $nombre y tengo $edad años\n\n$materias\n\n$resultadoEdad\n\nTotal: $total\n$mensajeDescuento",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}