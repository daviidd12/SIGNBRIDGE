package com.signbridge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.signbridge.ui.navigation.Screen
import com.signbridge.ui.screens.home.HomeScreen
import com.signbridge.ui.screens.onboarding.SplashScreen
import com.signbridge.ui.screens.onboarding.OnboardingScreen
import com.signbridge.ui.screens.camera.SignToTextScreen
import com.signbridge.ui.screens.history.HistoryScreen
import com.signbridge.ui.screens.settings.SettingsScreen
import com.signbridge.ui.screens.settings.InformationScreen
import com.signbridge.ui.screens.history.FavoritesScreen
import com.signbridge.ui.screens.history.DictionaryScreen
import com.signbridge.ui.screens.camera.TextToSignScreen
import com.signbridge.ui.theme.SignBridgeTheme

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.signbridge.ui.theme.LocalThemeController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeState = remember { mutableStateOf(true) }
            CompositionLocalProvider(LocalThemeController provides themeState) {
                SignBridgeTheme {
                    SignBridgeApp()
                }
            }
        }
    }
}

@Composable
fun SignBridgeApp() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
    ) {
        composable(Screen.Splash.route) {
            SplashScreen {
                navController.navigate(Screen.Onboarding1.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            }
        }

        composable(Screen.Onboarding1.route) {
            OnboardingScreen(
                title = "Traduce señas a texto en tiempo real",
                description = "Usa la cámara de tu dispositivo para reconocer el lenguaje de señas colombiano y convertirlo a texto.",
                emoji = "🤟",
                pageIndex = 0,
                onNext = { navController.navigate(Screen.Onboarding2.route) }
            )
        }

        composable(Screen.Onboarding2.route) {
            OnboardingScreen(
                title = "Convierte texto en lenguaje de señas",
                description = "Escribe lo que deseas comunicar y la app lo mostrará en lenguaje de señas con videos o avatares.",
                emoji = "⌨️",
                pageIndex = 1,
                onNext = { navController.navigate(Screen.Onboarding3.route) }
            )
        }

        composable(Screen.Onboarding3.route) {
            OnboardingScreen(
                title = "Diseñado para Colombia (LSC)",
                description = "Apoyamos la inclusión y el acceso a la comunicación para la comunidad sorda en todo el país.",
                emoji = "🇨🇴",
                pageIndex = 2,
                onNext = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Onboarding1.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToSignToText = { navController.navigate(Screen.SignToText.route) },
                onNavigateToTextToSign = { navController.navigate(Screen.TextToSign.route) },
                onNavigateToHistory = { navController.navigate(Screen.History.route) },
                onNavigateToInfo = { navController.navigate(Screen.Information.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        
        composable(Screen.SignToText.route) {
            SignToTextScreen()
        }

        composable(Screen.TextToSign.route) {
            TextToSignScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Information.route) {
            InformationScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToDictionary = { navController.navigate(Screen.Dictionary.route) },
                onNavigateToTips = { /* TODO */ }
            )
        }

        composable(Screen.History.route) {
            HistoryScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Settings.route) {
            SettingsScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Dictionary.route) {
            DictionaryScreen(onNavigateBack = { navController.popBackStack() })
        }

        composable(Screen.Favorites.route) {
            FavoritesScreen(onNavigateBack = { navController.popBackStack() })
        }
    }
}
