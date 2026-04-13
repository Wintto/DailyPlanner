package com.example.dailyplanner.screen.home

import app.cash.turbine.test
import com.example.dailyplanner.domain.model.HourSlot
import com.example.dailyplanner.domain.service.TaskService
import com.example.dailyplanner.presentation.screen.home.HomeViewModel
import com.example.dailyplanner.util.MainDispatcherRule
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test
import java.time.LocalDate

class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val taskService: TaskService = mockk()

    @Test
    fun `when date is selected, state updates and schedule is reloaded`() = runTest {
        val today = LocalDate.now()
        val tomorrow = today.plusDays(1)

        every { taskService.getDaySchedule(today) } returns flowOf(emptyList())

        val tomorrowMockSlots =
            listOf(HourSlot(tomorrow.atTime(10, 0), tomorrow.atTime(11, 0), emptyList()))
        every { taskService.getDaySchedule(tomorrow) } returns flowOf(tomorrowMockSlots)

        val viewModel = HomeViewModel(taskService)

        viewModel.state.test {
            val initialState = awaitItem()
            assertEquals(today, initialState.selectedDate)
            assertFalse(initialState.isLoading)

            viewModel.onDateSelected(tomorrow)

            val intermediateState = awaitItem()
            assertEquals(
                "Дата должна измениться на завтра",
                tomorrow,
                intermediateState.selectedDate
            )

            val finalState = awaitItem()
            assertEquals("Расписание должно обновиться", tomorrowMockSlots, finalState.schedule)

            verify(exactly = 1) { taskService.getDaySchedule(tomorrow) }
        }
    }
}