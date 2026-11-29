package com.example.sharedpreference

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import java.text.SimpleDateFormat
import java.util.*
enum class Pantalla {
    Configuracion,
    Principal
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val preferencias = Preferencias(applicationContext)

        // Punto extra: reinicio automático por día
        val hoy = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
        val ultimaFecha = preferencias.ultimaFecha()
        if (ultimaFecha.isNotEmpty() && ultimaFecha != hoy) {
            preferencias.guardarVasosHoy(0)
        }
        preferencias.guardarUltimaFecha(hoy)

        setContent {
            AguaApp(preferencias)
        }
    }
}

@Composable
fun AguaApp(preferencias: Preferencias) {

    var nombreGuardado by remember { mutableStateOf(preferencias.nombre()) }
    var metaGuardada by remember { mutableIntStateOf(preferencias.meta()) }
    var vasosHoy by remember { mutableIntStateOf(preferencias.vasosHoy()) }
    var modoOscuro by remember { mutableStateOf(preferencias.modoOscuro()) }

    // Determinar pantalla inicial
    var pantallaActual by remember {
        mutableStateOf(
            if (nombreGuardado.isNotBlank()) Pantalla.Principal
            else Pantalla.Configuracion
        )
    }

    // Borradores para la pantalla de configuración
    var borradorNombre by remember { mutableStateOf(preferencias.nombre()) }
    var borradorMeta by remember { mutableIntStateOf(preferencias.meta()) }

    MaterialTheme(
        colorScheme = if (modoOscuro) darkColorScheme() else lightColorScheme()
    ) {
        Surface(modifier = Modifier.fillMaxSize()) {

            when (pantallaActual) {

                Pantalla.Configuracion -> {
                    ConfiguracionScreen(
                        borradorNombre = borradorNombre,
                        onBorradorNombreChange = { borradorNombre = it },
                        borradorMeta = borradorMeta,
                        onBorradorMetaChange = { borradorMeta = it },
                        modoOscuro = modoOscuro,
                        onModoOscuroChange = {
                            modoOscuro = it
                            preferencias.guardarModoOscuro(it)
                        },
                        onGuardar = {
                            if (borradorNombre.isNotBlank()) {
                                nombreGuardado = borradorNombre
                                metaGuardada = borradorMeta
                                vasosHoy = 0
                                preferencias.guardarNombre(borradorNombre)
                                preferencias.guardarMeta(borradorMeta)
                                preferencias.guardarVasosHoy(0)
                                pantallaActual = Pantalla.Principal
                            }
                        },
                        onCerrarSesion = {
                            preferencias.borrarTodo()
                            nombreGuardado = ""
                            metaGuardada = 8
                            vasosHoy = 0
                            borradorNombre = ""
                            borradorMeta = 8
                            modoOscuro = false
                            pantallaActual = Pantalla.Configuracion
                        }
                    )
                }

                Pantalla.Principal -> {
                    PrincipalScreen(
                        nombre = nombreGuardado,
                        meta = metaGuardada,
                        vasosHoy = vasosHoy,
                        onSumar = {
                            if (vasosHoy < metaGuardada) {
                                vasosHoy++
                                preferencias.guardarVasosHoy(vasosHoy)
                            }
                        },
                        onRestar = {
                            if (vasosHoy > 0) {
                                vasosHoy--
                                preferencias.guardarVasosHoy(vasosHoy)
                            }
                        },
                        onReiniciarDia = {
                            vasosHoy = 0
                            preferencias.guardarVasosHoy(0)
                        },
                        onAjustes = {
                            borradorNombre = nombreGuardado
                            borradorMeta = metaGuardada
                            pantallaActual = Pantalla.Configuracion
                        }
                    )
                }
            }
        }
    }
}

