package com.example.dailyplanner.presentation.screen.add

import java.time.LocalDate
import java.time.LocalTime

data class AddTaskState(
    val title: String = "",
    val description: String = "",
    val date: LocalDate = LocalDate.now(),
    val timeStart: LocalTime = LocalTime.now(),
    val timeEnd: LocalTime = LocalTime.now().plusHours(1),
    val errorMessage: String? = null,
    val isSaved: Boolean = false
)