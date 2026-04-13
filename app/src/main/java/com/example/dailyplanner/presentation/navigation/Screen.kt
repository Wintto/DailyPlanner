package com.example.dailyplanner.presentation.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object AddTask : Screen("add_task_screen")
    object TaskDetail : Screen("task_detail/{taskId}") {
        fun createRoute(taskId: Int) = "task_detail/$taskId"

    }
}