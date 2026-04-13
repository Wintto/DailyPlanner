package com.example.dailyplanner.domain.service

import com.example.dailyplanner.domain.model.HourSlot
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import com.example.dailyplanner.domain.model.Task


interface TaskService {
    // Возвращает 24 слота (от 00:00 до 23:00) для конкретной даты
    fun getDaySchedule(date: LocalDate): Flow<List<HourSlot>>
    fun getTaskById(id: Int): Flow<Task?>
    suspend fun createNewTask(
        name: String,
        description: String,
        date: LocalDate,
        timeStart: java.time.LocalTime,
        timeEnd: java.time.LocalTime
    ): Result<Unit>
    suspend fun deleteTask(task: Task)
}
