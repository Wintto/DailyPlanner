package com.example.dailyplanner.data.mapper

import com.example.dailyplanner.data.local.TaskEntity
import com.example.dailyplanner.domain.model.Task

// Из Room в Domain
fun TaskEntity.toDomain(): Task {
    return Task(
        id = this.id,
        dateStart = this.dateStart,
        dateFinish = this.dateFinish,
        name = this.name,
        description = this.description
    )
}

// Из Domain в Room
fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = this.id,
        dateStart = this.dateStart,
        dateFinish = this.dateFinish,
        name = this.name,
        description = this.description
    )
}