package com.example.sharedpreference

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.progressSemantics
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun PrincipalScreen(
    nombre: String,
    meta: Int,
    vasosHoy: Int,
    onSumar: () -> Unit,
    onRestar: () -> Unit,
    onReiniciarDia: () -> Unit,
    onAjustes: () -> Unit
) {
    val progreso = if (meta > 0) vasosHoy.toFloat() / meta.toFloat() else 0f
    val metaCumplida = vasosHoy >= meta && meta > 0

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Hola, $nombre",
                style = MaterialTheme.typography.headlineMedium
            )
            TextButton(onClick = onAjustes) { Text("Ajustes") }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text("Hoy has tomado")
        Text(
            text = "$vasosHoy / $meta",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        LinearProgressIndicator(
            progress = { progreso.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(16.dp)
                .progressSemantics()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(32.dp)) {
            Button(onClick = onRestar, enabled = vasosHoy > 0) { Text("-") }
            Button(onClick = onSumar, enabled = vasosHoy < meta) { Text("+") }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(onClick = onReiniciarDia) {
            Text("Reiniciar día")
        }

        if (metaCumplida) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "¡Meta cumplida! ",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPrincipal() {
    MaterialTheme {
        PrincipalScreen(
            nombre = "Nay",
            meta = 8,
            vasosHoy = 5,
            onSumar = {},
            onRestar = {},
            onReiniciarDia = {},
            onAjustes = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPrincipalMetaCumplida() {
    MaterialTheme {
        PrincipalScreen(
            nombre = "Nay",
            meta = 8,
            vasosHoy = 8,
            onSumar = {},
            onRestar = {},
            onReiniciarDia = {},
            onAjustes = {}
        )
    }
}

