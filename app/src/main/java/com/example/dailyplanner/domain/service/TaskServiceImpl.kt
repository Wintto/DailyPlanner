package com.example.dailyplanner.domain.service

import com.example.dailyplanner.domain.model.HourSlot
import com.example.dailyplanner.domain.model.Task
import com.example.dailyplanner.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Instant
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId

class TaskServiceImpl(
    private val repository: TaskRepository
) : TaskService {

    override fun getDaySchedule(date: LocalDate): Flow<List<HourSlot>> {
        return repository.getAllTasks().map { allTasks ->
            val slots = (0..23).map { hour ->
                val startOfHour = date.atTime(hour, 0)
                val endOfHour = startOfHour.plusHours(1)

                // Фильтруем задачи: берем только те, которые пересекаются с этим часом
                val tasksInThisHour = allTasks.filter { task ->
                    val taskStart = Instant.ofEpochSecond(task.dateStart)
                        .atZone(ZoneId.systemDefault()).toLocalDateTime()
                    val taskEnd = Instant.ofEpochSecond(task.dateFinish)
                        .atZone(ZoneId.systemDefault()).toLocalDateTime()

                    // Условие пересечения временных отрезков
                    taskStart.isBefore(endOfHour) && taskEnd.isAfter(startOfHour)
                }

                HourSlot(
                    timeStart = startOfHour,
                    timeEnd = endOfHour,
                    tasks = tasksInThisHour
                )
            }
            slots
        }
    }
    override fun getTaskById(id: Int): Flow<Task?> {
        return repository.getTaskById(id)
    }
    override suspend fun createNewTask(
        name: String,
        description: String,
        date: LocalDate,
        timeStart: LocalTime,
        timeEnd: LocalTime
    ): Result<Unit> {
        if (name.isBlank()) {
            return Result.failure(IllegalArgumentException("Название не может быть пустым"))
        }
        if (!timeEnd.isAfter(timeStart)) {
            return Result.failure(IllegalArgumentException("Время окончания должно быть позже времени начала"))
        }

        val zone = ZoneId.systemDefault()
        val dateStart = date.atTime(timeStart).atZone(zone).toEpochSecond()
        val dateFinish = date.atTime(timeEnd).atZone(zone).toEpochSecond()

        val newTask = Task(
            id = 0,
            dateStart = dateStart,
            dateFinish = dateFinish,
            name = name,
            description = description
        )

        repository.addTask(newTask)
        return Result.success(Unit)
    }

    override suspend fun deleteTask(task: Task) {
        repository.deleteTask(task)
    }
}