package com.signbridge.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.signbridge.ui.theme.NeonGreen
import com.signbridge.ui.theme.SurfaceDark

@Composable
fun HomeScreen(
    onNavigateToSignToText: () -> Unit,
    onNavigateToTextToSign: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToInfo: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                onHistoryClick = onNavigateToHistory,
                onInfoClick = onNavigateToInfo,
                onSettingsClick = onNavigateToSettings
            )
        },
        containerColor = Color(0xFF121212)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize()
        ) {
            Text(
                text = "¡Hola!",
                color = NeonGreen,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "¿Qué deseas hacer hoy?",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 16.sp
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(modifier = Modifier.fillMaxWidth()) {
                HomeCard(
                    title = "Señas a texto",
                    subtitle = "Traduce lenguaje de señas a texto",
                    icon = Icons.Default.CameraAlt,
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToSignToText
                )
                Spacer(modifier = Modifier.width(16.dp))
                HomeCard(
                    title = "Texto a señas",
                    subtitle = "Traducir texto a lenguaje de señas",
                    icon = Icons.Default.Keyboard,
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToTextToSign
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(modifier = Modifier.fillMaxWidth()) {
                HomeCard(
                    title = "Historial",
                    subtitle = "Ver traducciones recientes",
                    icon = Icons.Default.History,
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToHistory
                )
                Spacer(modifier = Modifier.width(16.dp))
                HomeCard(
                    title = "Información",
                    subtitle = "Aprende sobre la LSC y recursos",
                    icon = Icons.Default.Info,
                    modifier = Modifier.weight(1f),
                    onClick = onNavigateToInfo
                )
            }
        }
    }
}

@Composable
fun HomeCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(180.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = NeonGreen,
                modifier = Modifier.size(32.dp)
            )
            Column {
                Text(
                    text = title,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = subtitle,
                    color = Color.White.copy(alpha = 0.6f),
                    fontSize = 12.sp,
                    lineHeight = 16.sp
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    onHistoryClick: () -> Unit,
    onInfoClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    NavigationBar(
        containerColor = SurfaceDark,
        contentColor = NeonGreen
    ) {
        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Inicio") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = NeonGreen,
                unselectedIconColor = Color.Gray,
                indicatorColor = NeonGreen.copy(alpha = 0.1f)
            )
        )
        NavigationBarItem(
            selected = false,
            onClick = onHistoryClick,
            icon = { Icon(Icons.Default.History, contentDescription = null) },
            label = { Text("Historial") }
        )
        NavigationBarItem(
            selected = false,
            onClick = onInfoClick,
            icon = { Icon(Icons.Default.Info, contentDescription = null) },
            label = { Text("Información") }
        )
        NavigationBarItem(
            selected = false,
            onClick = onSettingsClick,
            icon = { Icon(Icons.Default.Settings, contentDescription = null) },
            label = { Text("Ajustes") }
        )
    }
}
