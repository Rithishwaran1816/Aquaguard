package com.example.aquaguard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.imePadding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.aquaguard.navigation.NavGraph
import com.example.aquaguard.navigation.Screen
import com.example.aquaguard.navigation.rememberNavController
import com.example.aquaguard.ui.theme.AquaguardTheme
import com.example.aquaguard.ui.components.GlassBottomNavigation
import com.example.aquaguard.ui.components.NavigationItem
import com.example.aquaguard.ui.components.CustomIcons
import com.example.aquaguard.viewmodel.AuthViewModel
import com.example.aquaguard.viewmodel.SymptomViewModel
import com.example.aquaguard.viewmodel.WaterIntakeViewModel
import com.example.aquaguard.viewmodel.WaterViewModel
import com.example.aquaguard.viewmodel.ChatViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val appContainer = (application as AquaguardApplication).container
        val authViewModel = AuthViewModel(appContainer.authRepository)
        val symptomViewModel = SymptomViewModel(appContainer.symptomRepository)
        val waterIntakeViewModel = WaterIntakeViewModel(appContainer.waterIntakeRepository)
        val waterQualityViewModel = WaterViewModel(appContainer.waterRepository)
        val chatViewModel = ChatViewModel(appContainer.chatRepository)

        enableEdgeToEdge()
        setContent {
            AquaguardTheme {
                val navController = rememberNavController()

                val navItems = listOf(
                    NavigationItem("Home", { mod, tint -> CustomIcons.Home(mod, tint) }, Screen.Dashboard.route),
                    NavigationItem("Water", { mod, tint -> CustomIcons.Water(mod, tint) }, Screen.WaterReport.route),
                    NavigationItem("Symptoms", { mod, tint -> CustomIcons.Symptom(mod, tint) }, Screen.Symptom.route),
                    NavigationItem("AI Chat", { mod, tint -> CustomIcons.Chat(mod, tint) }, Screen.Chatbot.route),
                    NavigationItem("SOS", { mod, tint -> CustomIcons.Emergency(mod, tint) }, Screen.Emergency.route),
                    NavigationItem("Profile", { mod, tint -> CustomIcons.Profile(mod, tint) }, Screen.Profile.route)
                )

                val currentRoute = navController.currentRoute
                val showBottomNav = currentRoute != Screen.Login.route &&
                                    currentRoute != Screen.Signup.route &&
                                    currentRoute != Screen.Splash.route &&
                                    currentRoute.isNotEmpty()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showBottomNav) {
                            val activeIndex = when (currentRoute) {
                                Screen.Dashboard.route -> 0
                                Screen.WaterReport.route -> 1
                                Screen.Symptom.route -> 2
                                Screen.Chatbot.route -> 3
                                Screen.Emergency.route -> 4
                                Screen.Profile.route -> 5
                                else -> 0
                            }
                            GlassBottomNavigation(
                                items = navItems,
                                selectedIndex = activeIndex,
                                onItemSelected = { index ->
                                    val destination = when (index) {
                                        0 -> Screen.Dashboard.route
                                        1 -> Screen.WaterReport.route
                                        2 -> Screen.Symptom.route
                                        3 -> Screen.Chatbot.route
                                        4 -> Screen.Emergency.route
                                        5 -> Screen.Profile.route
                                        else -> Screen.Dashboard.route
                                    }
                                    navController.navigate(destination) {
                                        popUpTo(Screen.Dashboard.route) { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .consumeWindowInsets(innerPadding)
                            .imePadding()
                    ) {
                        NavGraph(
                            navController = navController,
                            authViewModel = authViewModel,
                            symptomViewModel = symptomViewModel,
                            waterQualityViewModel = waterQualityViewModel,
                            waterIntakeViewModel = waterIntakeViewModel,
                            chatViewModel = chatViewModel
                        )
                    }
                }
            }
        }
    }
}
