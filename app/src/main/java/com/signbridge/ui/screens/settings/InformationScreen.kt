package com.signbridge.ui.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.signbridge.ui.theme.NeonGreen
import com.signbridge.ui.theme.SignBridgeTheme
import com.signbridge.ui.theme.SurfaceDark

@kotlin.OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InformationScreen(
    onNavigateBack: () -> Unit,
    onNavigateToDictionary: () -> Unit,
    onNavigateToTips: () -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    var dialogTitle by remember { mutableStateOf("") }
    var dialogContent by remember { mutableStateOf("") }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Entendido", color = NeonGreen)
                }
            },
            title = { Text(dialogTitle, color = Color.White) },
            text = { Text(dialogContent, color = Color.White.copy(alpha = 0.8f)) },
            containerColor = SurfaceDark
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Información", color = Color.White, fontWeight = FontWeight.Bold) },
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
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceDark)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Sobre la Lengua de Señas Colombiana (LSC)",
                        color = NeonGreen,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "La LSC es la lengua natural de la comunidad sorda en Colombia. Es una lengua visual-gestual con su propia estructura gramatical.",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text("Recursos útiles", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            
            ResourceItem(
                title = "Diccionario básico LSC",
                icon = Icons.Default.Book,
                onClick = onNavigateToDictionary
            )
            ResourceItem(
                title = "Frases comunes",
                icon = Icons.Default.ChatBubble,
                onClick = { 
                    dialogTitle = "Frases comunes"
                    dialogContent = "1. ¿Cómo estás?\n2. Mucho gusto\n3. ¿Dónde queda...?\n4. Gracias por tu ayuda"
                    showDialog = true
                }
            )
            ResourceItem(
                title = "Consejos para comunicarte",
                icon = Icons.Default.Lightbulb,
                onClick = { 
                    dialogTitle = "Consejos"
                    dialogContent = "• Mantén contacto visual.\n• No grites, articula con naturalidad.\n• Usa expresiones faciales claras."
                    showDialog = true
                }
            )
            ResourceItem(
                title = "Organizaciones en Colombia",
                icon = Icons.Default.Business,
                onClick = { 
                    dialogTitle = "Organizaciones"
                    dialogContent = "• Fenascol (Federación Nacional de Sordos)\n• INSOR (Instituto Nacional para Sordos)"
                    showDialog = true
                }
            )
        }
    }
}

@Composable
fun ResourceItem(title: String, icon: ImageVector, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        color = Color.Transparent,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = NeonGreen, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, color = Color.White, fontSize = 16.sp, modifier = Modifier.weight(1f))
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.Gray)
        }
    }
}
