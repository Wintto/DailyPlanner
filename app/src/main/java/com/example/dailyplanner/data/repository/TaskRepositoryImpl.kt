package com.example.dailyplanner.data.repository

import com.example.dailyplanner.data.local.TaskDao
import com.example.dailyplanner.data.mapper.toDomain
import com.example.dailyplanner.data.mapper.toEntity
import com.example.dailyplanner.domain.model.Task
import com.example.dailyplanner.domain.repository.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class TaskRepositoryImpl(
    private val dao: TaskDao
) : TaskRepository {

    override fun getAllTasks(): Flow<List<Task>> {
        return dao.getAllTasks().map { list ->
            list.map { entity -> entity.toDomain() }
        }
    }

    override fun getTaskById(id: Int): Flow<Task?> {
        return dao.getTaskById(id).map { entity ->
            entity?.toDomain()
        }
    }

    override suspend fun addTask(task: Task) {
        withContext(Dispatchers.IO) {
            dao.insertTask(task.toEntity())
        }
    }

    override suspend fun deleteTask(task: Task) {
        withContext(Dispatchers.IO) {
            dao.deleteTask(task.toEntity())
        }
    }
}