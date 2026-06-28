package com.example.aquaguard.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Signup : Screen("signup")
    object Dashboard : Screen("dashboard")
    object Symptom : Screen("symptom")
    object WaterReport : Screen("water_report")
    object Chatbot : Screen("chatbot")
    object Profile : Screen("profile")
    object Emergency : Screen("emergency")
}
