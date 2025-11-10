package com.example.task_4

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.fragment.app.FragmentActivity
import com.example.task_4.ui.AppNavigation
import com.example.task_4.ui.theme.Task5Theme


class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Task5Theme {
                AppNavigation()
            }
        }
    }
}