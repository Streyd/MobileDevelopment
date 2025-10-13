package com.example.task_4

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable


@Serializable
object Login

@Serializable
object Success

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login_screen"
    ) {
        composable<Login> {
            LoginScreen(
                onNavigateToSuccess = {
                    navController.navigate(Success)
                }
            )
        }
        composable<Success> {
            SuccessScreen(
                onBack = { navController.popBackStack() },
                onNavigateToLogin = { navController.navigate(Login) }
            )
        }
    }
}
