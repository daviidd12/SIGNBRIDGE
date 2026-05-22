package com.signbridge.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding1 : Screen("onboarding1")
    object Onboarding2 : Screen("onboarding2")
    object Onboarding3 : Screen("onboarding3")
    object Home : Screen("home")
    object SignToText : Screen("sign_to_text")
    object TextToSign : Screen("text_to_sign")
    object History : Screen("history")
    object Information : Screen("information")
    object Settings : Screen("settings")
    object Favorites : Screen("favorites")
    object Dictionary : Screen("dictionary")
    object About : Screen("about")
}
