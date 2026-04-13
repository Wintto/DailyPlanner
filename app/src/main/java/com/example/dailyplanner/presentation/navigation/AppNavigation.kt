package com.example.dailyplanner.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.dailyplanner.presentation.screen.add.AddTaskScreen
import com.example.dailyplanner.presentation.screen.add.AddTaskViewModel
import com.example.dailyplanner.domain.service.TaskService
import com.example.dailyplanner.presentation.screen.detail.TaskDetailScreen
import com.example.dailyplanner.presentation.screen.detail.TaskDetailViewModel
import com.example.dailyplanner.presentation.screen.home.HomeScreen
import com.example.dailyplanner.presentation.screen.home.HomeViewModel

@Composable
fun AppNavigation(taskService: TaskService) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(route = Screen.Home.route) {
            val homeViewModel: HomeViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    @Suppress("UNCHECKED_CAST")
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return HomeViewModel(taskService) as T
                    }
                }
            )

            HomeScreen(
                viewModel = homeViewModel,
                onTaskClick = { taskId ->
                    navController.navigate(Screen.TaskDetail.createRoute(taskId))
                },
                onAddTaskClick = {
                    navController.navigate(Screen.AddTask.route)
                }
            )
        }

        composable(
            route = Screen.TaskDetail.route,
            arguments = listOf(navArgument("taskId") { type = NavType.IntType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt("taskId") ?: return@composable

            val detailViewModel: TaskDetailViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    @Suppress("UNCHECKED_CAST")
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return TaskDetailViewModel(taskId, taskService) as T
                    }
                }
            )

            TaskDetailScreen(
                viewModel = detailViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(route = Screen.AddTask.route) {
            val addViewModel: AddTaskViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    @Suppress("UNCHECKED_CAST")
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return AddTaskViewModel(taskService) as T
                    }
                }
            )

            AddTaskScreen(
                viewModel = addViewModel,
                onBackClick = { navController.popBackStack() },
                onTaskSaved = {
                    navController.popBackStack()
                }
            )
        }
}}