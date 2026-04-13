package com.example.dailyplanner.presentation.screen.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyplanner.domain.service.TaskService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TaskDetailViewModel(
    private val taskId: Int,
    private val taskService: TaskService
) : ViewModel() {

    private val _state = MutableStateFlow(TaskDetailState())
    val state: StateFlow<TaskDetailState> = _state.asStateFlow()

    init {
        loadTask()
    }

    private fun loadTask() {
        taskService.getTaskById(taskId)
            .onEach { task ->
                if (task != null) {
                    _state.update { it.copy(task = task, isLoading = false) }
                } else {
                    _state.update { it.copy(isLoading = false, error = "Task not found") }
                }
            }
            .launchIn(viewModelScope)
    }

    fun deleteTask() {
        val currentTask = _state.value.task ?: return
        viewModelScope.launch {
            taskService.deleteTask(currentTask)
            _state.update { it.copy(isDeleted = true) }
        }
    }
}