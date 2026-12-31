package com.capora.app.ui.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Welcome : Screen("welcome")
    data object Login : Screen("login")
    data object Register : Screen("register")
    data object Home : Screen("home")
    data object Profile : Screen("profile")
    data object LegalAwareness : Screen("legal_awareness")
    data object QuizCategories : Screen("quiz_categories")
    data object Quiz : Screen("quiz")
    data object Results : Screen("results")
}
