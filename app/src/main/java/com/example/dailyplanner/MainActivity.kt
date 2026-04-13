package com.example.dailyplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.room.Room
import com.example.dailyplanner.data.local.AppDatabase
import com.example.dailyplanner.data.repository.TaskRepositoryImpl
import com.example.dailyplanner.domain.service.TaskServiceImpl
import com.example.dailyplanner.presentation.navigation.AppNavigation
import com.example.dailyplanner.presentation.theme.DailyPlannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "planner_database"
        ).build()

        val repository = TaskRepositoryImpl(database.taskDao)

        val service = TaskServiceImpl(repository)

        setContent {
            DailyPlannerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(taskService = service)
                }
            }
        }
    }
}