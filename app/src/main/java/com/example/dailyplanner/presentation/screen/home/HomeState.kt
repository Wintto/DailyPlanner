package com.example.dailyplanner.presentation.screen.home

import com.example.dailyplanner.domain.model.HourSlot
import java.time.LocalDate

data class HomeState(
    val selectedDate: LocalDate = LocalDate.now(),
    val schedule: List<HourSlot> = emptyList(),
    val isLoading: Boolean = false
)