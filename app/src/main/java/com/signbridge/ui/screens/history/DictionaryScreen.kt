package com.signbridge.ui.screens.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.signbridge.ui.theme.NeonGreen
import com.signbridge.ui.theme.SignBridgeTheme
import com.signbridge.ui.theme.SurfaceDark

data class DictionaryEntry(val word: String, val meaning: String)

@kotlin.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun DictionaryScreen(onNavigateBack: () -> Unit) {
    val dictionary = listOf(
        DictionaryEntry("Hola", "Saludo básico en LSC."),
        DictionaryEntry("Gracias", "Expresión de gratitud."),
        DictionaryEntry("Por favor", "Petición cordial."),
        DictionaryEntry("Amigo / Amiga", "Persona con afecto."),
        DictionaryEntry("Familia", "Grupo de parientes.")
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Diccionario LSC", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color(0xFF121212))
            )
        },
        containerColor = Color(0xFF121212)
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(horizontal = 24.dp)) {
            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                placeholder = { Text("Buscar palabras", color = Color.Gray) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray) },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.Gray.copy(alpha = 0.3f),
                    focusedBorderColor = NeonGreen
                )
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(dictionary) { entry ->
                    DictionaryCard(entry)
                }
            }
        }
    }
}

@Composable
fun DictionaryCard(entry: DictionaryEntry) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = entry.word, color = NeonGreen, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = entry.meaning, color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
            }
            Icon(Icons.Default.PlayCircle, contentDescription = null, tint = NeonGreen, modifier = Modifier.size(32.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DictionaryPreview() {
    SignBridgeTheme {
        DictionaryScreen(onNavigateBack = {})
    }
}
