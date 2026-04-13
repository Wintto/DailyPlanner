package com.example.dailyplanner.domain.model

import java.time.LocalDateTime

data class HourSlot(
    val timeStart: LocalDateTime, // Начало часа
    val timeEnd: LocalDateTime,   // Конец часа
    val tasks: List<Task>         // Дела, которые попадают в этот час
)