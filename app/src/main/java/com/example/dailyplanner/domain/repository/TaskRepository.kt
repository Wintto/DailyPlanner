package com.example.dailyplanner.domain.repository

import com.example.dailyplanner.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getAllTasks(): Flow<List<Task>>
    fun getTaskById(id: Int): Flow<Task?>
    suspend fun addTask(task: Task)
    suspend fun deleteTask(task: Task)
}
