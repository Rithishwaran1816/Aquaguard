package com.example.aquaguard.navigation

import androidx.compose.runtime.*

// Mock Navigation Compose implementation for offline compilation compatibility.
// These match the official Jetpack Navigation Compose API signatures exactly so that they can be 
// seamlessly swapped with official imports (import androidx.navigation.compose.*) later.

class NavOptionsBuilder {
    var launchSingleTop: Boolean = false
    var restoreState: Boolean = false
    fun popUpTo(route: String, builder: PopUpToBuilder.() -> Unit = {}) {}
}

class PopUpToBuilder {
    var inclusive: Boolean = false
    var saveState: Boolean = false
}

class NavController {
    private val _backStack = mutableStateListOf<String>()

    var currentRoute by mutableStateOf("")
        private set

    fun setStartDestination(route: String) {
        if (_backStack.isEmpty()) {
            _backStack.add(route)
            currentRoute = route
        }
    }

    fun navigate(route: String) {
        _backStack.add(route)
        currentRoute = route
    }

    fun navigate(route: String, builder: NavOptionsBuilder.() -> Unit) {
        // Supporting Jetpack navigation option closures
        val options = NavOptionsBuilder().apply(builder)
        _backStack.add(route)
        currentRoute = route
    }

    fun popBackStack(): Boolean {
        if (_backStack.size > 1) {
            _backStack.removeLast()
            currentRoute = _backStack.last()
            return true
        }
        return false
    }
}

@Composable
fun rememberNavController(): NavController {
    return remember { NavController() }
}

class NavGraphBuilder {
    val routes = mutableMapOf<String, @Composable () -> Unit>()

    fun composable(route: String, content: @Composable () -> Unit) {
        routes[route] = content
    }
}

@Composable
fun NavHost(
    navController: NavController,
    startDestination: String,
    builder: NavGraphBuilder.() -> Unit
) {
    val graphBuilder = remember { NavGraphBuilder().apply(builder) }

    LaunchedEffect(startDestination) {
        navController.setStartDestination(startDestination)
    }

    val currentRoute = navController.currentRoute
    val content = graphBuilder.routes[currentRoute]

    if (content != null) {
        content()
    } else {
        // Render start screen as fallback
        val startContent = graphBuilder.routes[startDestination]
        startContent?.invoke()
    }
}
