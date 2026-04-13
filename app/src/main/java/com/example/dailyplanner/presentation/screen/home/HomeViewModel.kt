package com.example.dailyplanner.presentation.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyplanner.domain.service.TaskService
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import java.time.LocalDate

class HomeViewModel(
    private val taskService: TaskService
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    private var scheduleJob: Job? = null

    init {
        loadScheduleForDate(_state.value.selectedDate)
    }

    fun onDateSelected(date: LocalDate) {
        _state.update { it.copy(selectedDate = date) }
        loadScheduleForDate(date)
    }

    private fun loadScheduleForDate(date: LocalDate) {
        scheduleJob?.cancel()

        scheduleJob = taskService.getDaySchedule(date)
            .onEach { slots ->
                _state.update { it.copy(schedule = slots, isLoading = false) }
            }
            .launchIn(viewModelScope)
    }
}