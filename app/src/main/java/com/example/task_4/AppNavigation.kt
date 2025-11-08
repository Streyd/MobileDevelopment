package com.example.task_4

import android.view.View
import android.view.ViewGroup.LayoutParams
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentContainerView
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.task_4.ui.EpisodesFragment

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
            val context = LocalContext.current

            AndroidView(factory = { ctx ->
                val container = FragmentContainerView(ctx).apply {
                    id = View.generateViewId()
                    layoutParams = LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT)
                }

                container.post {
                    if (fragmentActivity != null) {
                        val episodesFragment = EpisodesFragment()
                        fragmentActivity.supportFragmentManager
                            .beginTransaction()
                            .replace(container.id, episodesFragment)
                            .commitAllowingStateLoss()
                    }
                }
                container
            }, modifier = Modifier.fillMaxSize())
        }

    }
}
