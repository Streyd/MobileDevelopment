package com.example.task_4

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login_screen"
    ) {
        composable("login_screen") {
            LoginScreen(
                onNavigateToSuccess = {
                    navController.navigate("success_screen")
                }
            )
        }
        composable("success_screen") {
            SuccessScreen(
                onBack = { navController.popBackStack() },
                onNavigateToLogin = { navController.navigate("login_screen") }
            )
        }
    }
}
