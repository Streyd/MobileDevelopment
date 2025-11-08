package com.example.task_4

import android.view.View
import android.view.ViewGroup.LayoutParams
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentContainerView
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
            val fragmentActivity = LocalActivity.current as? FragmentActivity

            AndroidView(
                factory = { context ->
                    // создаём контейнер для фрагмента
                    val container = FragmentContainerView(context).apply {
                        id = View.generateViewId()
                        layoutParams = LayoutParams(
                            LayoutParams.MATCH_PARENT,
                            LayoutParams.MATCH_PARENT
                        )
                    }

                    // создаём фрагмент
                    val successFragment = SuccessFragment().apply {
                        callbacks = object : SuccessFragment.Callbacks {
                            override fun onBack() {
                                navController.popBackStack()
                            }

                            override fun onNavigateToLogin() {
                                navController.navigate("login_screen") {
                                    popUpTo("login_screen") { inclusive = true }
                                }
                            }
                        }
                    }

                    // Очень важно: выполняем транзакцию после того,
                    // как View реально добавлен в иерархию
                    container.post {
                        fragmentActivity?.supportFragmentManager
                            ?.beginTransaction()
                            ?.replace(container.id, successFragment)
                            ?.commitAllowingStateLoss()
                    }

                    container
                },
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
