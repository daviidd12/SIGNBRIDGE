package com.signbridge.ui.screens.history

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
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

data class HistoryItem(val id: Int, val text: String, val date: String, val time: String, val isFavorite: Boolean = false)

@kotlin.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(onNavigateBack: () -> Unit) {
    val historyList = listOf(
        HistoryItem(1, "Hola, ¿cómo estás?", "Hoy", "10:45 a. m."),
        HistoryItem(2, "Mucho gusto, mi nombre es...", "Hoy", "9:30 a. m."),
        HistoryItem(3, "¿En qué puedo ayudarte?", "Hoy", "8:15 a. m."),
        HistoryItem(4, "Gracias por tu ayuda", "Ayer", "5:20 p. m.", true),
        HistoryItem(5, "Nos vemos luego", "Ayer", "3:10 p. m.")
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Historial", color = Color.White, fontWeight = FontWeight.Bold) },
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
            // Search Bar Placeholder
            OutlinedTextField(
                value = "",
                onValueChange = {},
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                placeholder = { Text("Buscar en el historial", color = Color.Gray) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Gray) },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.Gray.copy(alpha = 0.3f),
                    focusedBorderColor = NeonGreen
                )
            )

            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                val grouped = historyList.groupBy { it.date }
                grouped.forEach { (date, items) ->
                    item {
                        Text(text = date, color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(vertical = 8.dp))
                    }
                    items(items) { item ->
                        HistoryCard(item)
                    }
                }
            }
        }
    }
}

@Composable
fun HistoryCard(item: HistoryItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(40.dp).background(NeonGreen.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Message, contentDescription = null, tint = NeonGreen, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.text, color = Color.White, fontWeight = FontWeight.Medium, fontSize = 16.sp)
                Text(text = item.time, color = Color.Gray, fontSize = 12.sp)
            }
            Icon(
                imageVector = if (item.isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                contentDescription = null,
                tint = if (item.isFavorite) NeonGreen else Color.Gray
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HistoryPreview() {
    SignBridgeTheme {
        HistoryScreen(onNavigateBack = {})
    }
}
