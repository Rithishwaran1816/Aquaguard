package com.example.aquaguard.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.aquaguard.ui.auth.LoginScreen
import com.example.aquaguard.ui.auth.SignupScreen
import com.example.aquaguard.ui.chatbot.ChatbotScreen
import com.example.aquaguard.ui.dashboard.DashboardScreen
import com.example.aquaguard.ui.emergency.EmergencyScreen
import com.example.aquaguard.ui.profile.ProfileScreen
import com.example.aquaguard.ui.splash.SplashScreen
import com.example.aquaguard.ui.symptom.SymptomScreen
import com.example.aquaguard.ui.water.WaterReportScreen

import com.example.aquaguard.viewmodel.AuthViewModel
import com.example.aquaguard.viewmodel.SymptomViewModel
import com.example.aquaguard.viewmodel.WaterViewModel
import com.example.aquaguard.viewmodel.WaterIntakeViewModel
import com.example.aquaguard.viewmodel.ChatViewModel

@Composable
fun NavGraph(
    navController: NavController,
    authViewModel: AuthViewModel,
    symptomViewModel: SymptomViewModel,
    waterQualityViewModel: WaterViewModel,
    waterIntakeViewModel: WaterIntakeViewModel,
    chatViewModel: ChatViewModel,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    onSplashFinished = { navController.navigate(Screen.Login.route) }
                )
            }
            composable(Screen.Login.route) {
                LoginScreen(
                    viewModel = authViewModel,
                    onNavigateToDashboard = { navController.navigate(Screen.Dashboard.route) },
                    onNavigateToSignup = { navController.navigate(Screen.Signup.route) }
                )
            }
            composable(Screen.Signup.route) {
                SignupScreen(
                    viewModel = authViewModel,
                    onNavigateToDashboard = { navController.navigate(Screen.Dashboard.route) },
                    onNavigateToLogin = { navController.navigate(Screen.Login.route) }
                )
            }
            composable(Screen.Dashboard.route) {
                DashboardScreen(
                    onNavigateToSection = { section ->
                        val destinationRoute = when (section) {
                            "water" -> Screen.WaterReport.route
                            "symptom" -> Screen.Symptom.route
                            "ai" -> Screen.Chatbot.route
                            else -> Screen.Dashboard.route
                        }
                        navController.navigate(destinationRoute)
                    }
                )
            }
            composable(Screen.Symptom.route) {
                SymptomScreen(
                    viewModel = symptomViewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.WaterReport.route) {
                WaterReportScreen(
                    qualityViewModel = waterQualityViewModel,
                    intakeViewModel = waterIntakeViewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Chatbot.route) {
                ChatbotScreen(
                    viewModel = chatViewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Emergency.route) {
                EmergencyScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    onLogout = { navController.navigate(Screen.Login.route) }
                )
            }
        }
    }
}
