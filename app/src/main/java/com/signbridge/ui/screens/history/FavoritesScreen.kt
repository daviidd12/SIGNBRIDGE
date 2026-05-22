package com.signbridge.ui.screens.history

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.signbridge.ui.theme.SignBridgeTheme

@kotlin.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(onNavigateBack: () -> Unit) {
    val favorites = listOf(
        HistoryItem(1, "Buenos días", "Hoy", "8:00 a. m.", true),
        HistoryItem(2, "¿Cómo estás?", "Hoy", "8:05 a. m.", true),
        HistoryItem(3, "Muchas gracias", "Ayer", "9:00 p. m.", true),
        HistoryItem(4, "Por favor", "Ayer", "9:10 p. m.", true),
        HistoryItem(5, "Hasta luego", "Ayer", "9:15 p. m.", true)
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Favoritos", color = Color.White, fontWeight = FontWeight.Bold) },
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
        LazyColumn(
            modifier = Modifier.padding(padding).padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(favorites) { item ->
                HistoryCard(item)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FavoritesPreview() {
    SignBridgeTheme {
        FavoritesScreen(onNavigateBack = {})
    }
}
