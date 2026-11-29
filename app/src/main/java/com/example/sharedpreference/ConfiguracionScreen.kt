package com.example.sharedpreference

import androidx.compose.foundation.layout.Column

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ConfiguracionScreen(
    borradorNombre: String,
    onBorradorNombreChange: (String) -> Unit,
    borradorMeta: Int,
    onBorradorMetaChange: (Int) -> Unit,
    modoOscuro: Boolean,
    onModoOscuroChange: (Boolean) -> Unit,
    onGuardar: () -> Unit,
    onCerrarSesion: () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Configuración",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("Tu nombre:")
        OutlinedTextField(
            value = borradorNombre,
            onValueChange = onBorradorNombreChange,
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Meta diaria: $borradorMeta vasos")
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    if (borradorMeta > 1) onBorradorMetaChange(borradorMeta - 1)
                }
            ) { Text("-") }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = {
                    if (borradorMeta < 15) onBorradorMetaChange(borradorMeta + 1)
                }
            ) { Text("+") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Modo oscuro")
            Spacer(modifier = Modifier.width(8.dp))
            Switch(checked = modoOscuro, onCheckedChange = onModoOscuroChange)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = onGuardar) { Text("Guardar") }
            OutlinedButton(onClick = onCerrarSesion) { Text("Cerrar sesión") }
        }
    }
}
//MODOS CLAROS Y OSCUROS
@Preview(showBackground = true)
@Composable
fun PreviewConfiguracion() {
    MaterialTheme {
        ConfiguracionScreen(
            borradorNombre = "",
            onBorradorNombreChange = {},
            borradorMeta = 8,
            onBorradorMetaChange = {},
            modoOscuro = false,
            onModoOscuroChange = {},
            onGuardar = {},
            onCerrarSesion = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewConfiguracionOscuro() {
    MaterialTheme(colorScheme = darkColorScheme()) {
        ConfiguracionScreen(
            borradorNombre = "Nay",
            onBorradorNombreChange = {},
            borradorMeta = 10,
            onBorradorMetaChange = {},
            modoOscuro = true,
            onModoOscuroChange = {},
            onGuardar = {},
            onCerrarSesion = {}
        )
    }
}
