package com.example.dailyplanner.domain.service

import com.example.dailyplanner.domain.model.Task
import com.example.dailyplanner.domain.repository.TaskRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneId

class TaskServiceImplTest {

    private val repository: TaskRepository = mockk()
    private lateinit var service: TaskService

    @Before
    fun setUp() {
        service = TaskServiceImpl(repository)
    }

    @Test
    fun `getDaySchedule returns 24 slots with tasks grouped correctly by hour`() = runTest {
        val testDate = LocalDate.of(2023, 10, 15)
        val zone = ZoneId.systemDefault()

        // Создаем дело, которое длится с 14:15 до 15:45
        // Оно должно попасть в слот 14:00 и слот 15:00
        val taskStart = testDate.atTime(14, 15).atZone(zone).toEpochSecond()
        val taskEnd = testDate.atTime(15, 45).atZone(zone).toEpochSecond()
        val mockTask = Task(id = 1, dateStart = taskStart, dateFinish = taskEnd, name = "Test Task", description = "")

        every { repository.getAllTasks() } returns flowOf(listOf(mockTask))

        val slots = service.getDaySchedule(testDate).first()

        assertEquals("Должно быть ровно 24 слота", 24, slots.size)

        assertTrue("Слот 13:00 должен быть пуст", slots[13].tasks.isEmpty())

        assertEquals("Задача должна попасть в 14:00", 1, slots[14].tasks.size)
        assertEquals("Test Task", slots[14].tasks.first().name)

        assertEquals("Задача должна попасть в 15:00", 1, slots[15].tasks.size)

        assertTrue("Слот 16:00 должен быть пуст", slots[16].tasks.isEmpty())
    }
}