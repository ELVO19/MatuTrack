package com.okeyo.matatutransport.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector? = null) {
    object Splash : Screen("splash", "Splash")
    object Login : Screen("login", "Login")
    object SignUp : Screen("signup", "Sign Up")
    object Dashboard : Screen("dashboard", "Dashboard", Icons.Default.Dashboard)
    object Routes : Screen("routes", "Routes", Icons.Default.Route)
    object Fleet : Screen("fleet", "Fleet", Icons.Default.DirectionsBus)
    object Tracking : Screen("tracking", "Live Tracking", Icons.Default.LocationOn)
    object Fare : Screen("fare", "Fare Estimator", Icons.Default.Calculate)
    object Reports : Screen("reports", "Reports", Icons.Default.Warning)
    object Profile : Screen("profile", "Settings", Icons.Default.Settings)

    companion object {
        val drawerScreens = listOf(
            Dashboard,
            Routes,
            Fleet,
            Tracking,
            Fare,
            Reports,
            Profile
        )
    }
}
