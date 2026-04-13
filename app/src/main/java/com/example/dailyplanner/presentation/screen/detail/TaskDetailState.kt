package com.example.dailyplanner.presentation.screen.detail

import com.example.dailyplanner.domain.model.Task

data class TaskDetailState(
    val task: Task? = null,
    val isLoading: Boolean = true,
    val error: String? = null,
    val isDeleted: Boolean = false
)