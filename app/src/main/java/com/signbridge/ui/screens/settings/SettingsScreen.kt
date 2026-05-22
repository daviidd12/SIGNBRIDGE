package com.signbridge.ui.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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
import com.signbridge.ui.theme.LocalThemeController
import com.signbridge.ui.theme.SurfaceDark

@kotlin.OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onNavigateBack: () -> Unit) {
    val themeController = LocalThemeController.current
    var showDialog by remember { mutableStateOf(false) }
    var dialogTitle by remember { mutableStateOf("") }
    var dialogContent by remember { mutableStateOf("") }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cerrar", color = NeonGreen)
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
                title = { Text("Ajustes", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Preferencias", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(vertical = 16.dp))
            
            SettingsItem(
                title = "Idioma de la app", 
                subtitle = "Español", 
                icon = Icons.Default.Language,
                onClick = {
                    dialogTitle = "Idioma"
                    dialogContent = "Seleccionado: Español (Colombia).\nPróximamente soporte para Inglés."
                    showDialog = true
                }
            )
            
            SettingsSwitchItem(
                title = "Modo oscuro", 
                checked = themeController.value,
                onCheckedChange = { themeController.value = it },
                icon = Icons.Default.DarkMode
            )
            
            SettingsItem(
                title = "Tamaño del texto", 
                subtitle = "Mediano", 
                icon = Icons.Default.TextFields,
                onClick = {
                    dialogTitle = "Tamaño de texto"
                    dialogContent = "Ajuste actual: Mediano.\nPuedes cambiarlo en los ajustes de pantalla de tu sistema."
                    showDialog = true
                }
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color.Gray.copy(alpha = 0.2f))
            
            Text("Accesibilidad", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(vertical = 16.dp))
            
            var vibrateEnabled by remember { mutableStateOf(true) }
            SettingsSwitchItem(title = "Vibración", checked = vibrateEnabled, onCheckedChange = { vibrateEnabled = it }, icon = Icons.Default.Vibration)
            
            var highContrast by remember { mutableStateOf(false) }
            SettingsSwitchItem(title = "Contraste alto", checked = highContrast, onCheckedChange = { highContrast = it }, icon = Icons.Default.Contrast)
            
            var captions by remember { mutableStateOf(true) }
            SettingsSwitchItem(title = "Subtítulos en videos", checked = captions, onCheckedChange = { captions = it }, icon = Icons.Default.ClosedCaption)

            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color.Gray.copy(alpha = 0.2f))

            Text("Acerca de", color = Color.Gray, fontSize = 14.sp, modifier = Modifier.padding(vertical = 16.dp))
            
            SettingsItem(
                title = "Ayuda", 
                icon = Icons.Default.HelpOutline,
                onClick = {
                    dialogTitle = "Centro de Ayuda"
                    dialogContent = "Para reportar errores o sugerir mejoras, contáctanos en: soporte@signbridge.com"
                    showDialog = true
                }
            )
            
            SettingsItem(
                title = "Acerca de SignBridge", 
                icon = Icons.Default.Info,
                onClick = {
                    dialogTitle = "SignBridge v1.0"
                    dialogContent = "Una app para la inclusión.\nDesarrollada para unir comunidades mediante LSC."
                    showDialog = true
                }
            )
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun SettingsItem(title: String, subtitle: String? = null, icon: ImageVector, onClick: () -> Unit = {}) {
    Surface(
        onClick = onClick,
        color = Color.Transparent,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = NeonGreen, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 16.sp)
                if (subtitle != null) {
                    Text(subtitle, color = Color.Gray, fontSize = 12.sp)
                }
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.Gray)
        }
    }
}

@Composable
fun SettingsSwitchItem(title: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit, icon: ImageVector) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = NeonGreen, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, fontSize = 16.sp, modifier = Modifier.weight(1f))
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = NeonGreen,
                uncheckedThumbColor = Color.Gray,
                uncheckedTrackColor = Color.DarkGray
            )
        )
    }
}
