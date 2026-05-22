package com.signbridge.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = NeonGreen,
    secondary = SecondaryNeon,
    tertiary = TertiaryNeon,
    background = DarkBackground,
    surface = SurfaceDark,
    onPrimary = DarkBackground,
    onSecondary = DarkBackground,
    onTertiary = DarkBackground,
    onBackground = TextWhite,
    onSurface = TextWhite,
    error = ErrorRed
)

private val LightColorScheme = lightColorScheme(
    primary = SecondaryNeon,
    background = TextWhite,
    surface = Color(0xFFF5F5F5),
    onBackground = DarkBackground,
    onSurface = DarkBackground
)

// Global state for theme switching
val LocalThemeController = compositionLocalOf {
    mutableStateOf(true) // Default to dark
}

@Composable
fun SignBridgeTheme(
    content: @Composable () -> Unit
) {
    val isDark = LocalThemeController.current.value
    val colorScheme = if (isDark) DarkColorScheme else LightColorScheme
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !isDark
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
