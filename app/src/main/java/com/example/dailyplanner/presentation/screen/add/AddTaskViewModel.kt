package com.example.dailyplanner.presentation.screen.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyplanner.domain.service.TaskService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime

class AddTaskViewModel(
    private val taskService: TaskService
) : ViewModel() {

    private val _state = MutableStateFlow(AddTaskState())
    val state: StateFlow<AddTaskState> = _state.asStateFlow()

    fun updateTitle(title: String) = _state.update { it.copy(title = title, errorMessage = null) }
    fun updateDescription(desc: String) = _state.update { it.copy(description = desc) }
    fun updateDate(date: LocalDate) = _state.update { it.copy(date = date) }
    fun updateTimeStart(time: LocalTime) = _state.update { it.copy(timeStart = time, errorMessage = null) }
    fun updateTimeEnd(time: LocalTime) = _state.update { it.copy(timeEnd = time, errorMessage = null) }

    fun saveTask() {
        val currentState = _state.value
        viewModelScope.launch {
            val result = taskService.createNewTask(
                name = currentState.title,
                description = currentState.description,
                date = currentState.date,
                timeStart = currentState.timeStart,
                timeEnd = currentState.timeEnd
            )

            result.fold(
                onSuccess = {
                    _state.update { it.copy(isSaved = true) }
                },
                onFailure = { error ->
                    _state.update { it.copy(errorMessage = error.message) }
                }
            )
        }
    }
}