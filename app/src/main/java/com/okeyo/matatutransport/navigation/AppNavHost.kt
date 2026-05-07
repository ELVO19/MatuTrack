package com.okeyo.matatutransport.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.okeyo.matatutransport.ui.screens.splash.SplashScreen
import com.okeyo.matatutransport.ui.screens.auth.LoginScreen
import com.okeyo.matatutransport.ui.screens.auth.SignupScreen
import com.okeyo.matatutransport.ui.screens.dashboard.DashboardScreen
import com.okeyo.matatutransport.ui.screens.routes.RoutesScreen
import com.okeyo.matatutransport.ui.screens.fleet.FleetScreen
import com.okeyo.matatutransport.ui.screens.tracking.TrackingScreen
import com.okeyo.matatutransport.ui.screens.fare.FareScreen
import com.okeyo.matatutransport.ui.screens.reports.ReportsScreen
import com.okeyo.matatutransport.ui.screens.profile.ProfileScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) { SplashScreen(navController) }
        composable(Screen.Login.route) { LoginScreen(navController) }
        composable(Screen.SignUp.route) { SignupScreen(navController) }
        composable(Screen.Dashboard.route) { DashboardScreen(navController) }
        composable(Screen.Routes.route) { RoutesScreen(navController) }
        composable(Screen.Fleet.route) { FleetScreen(navController) }
        composable(Screen.Tracking.route) { TrackingScreen(navController) }
        composable(Screen.Fare.route) { FareScreen(navController) }
        composable(Screen.Reports.route) { ReportsScreen(navController) }
        composable(Screen.Profile.route) { ProfileScreen(navController) }
    }
}
