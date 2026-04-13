package com.example.dailyplanner.domain.util

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

object DateTimeFormatterUtil {

    fun formatDate(timestampSeconds: Long): String {
        val formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy")
        return Instant.ofEpochSecond(timestampSeconds)
            .atZone(ZoneId.systemDefault())
            .format(formatter)
    }

    // Возвращает время в виде "14:00"
    fun formatTime(timestampSeconds: Long): String {
        val formatter = DateTimeFormatter.ofPattern("HH:mm")
        return Instant.ofEpochSecond(timestampSeconds)
            .atZone(ZoneId.systemDefault())
            .format(formatter)
    }

    // Возвращает интервал: "14:00 - 15:00"
    fun formatTimeRange(startSeconds: Long, finishSeconds: Long): String {
        return "${formatTime(startSeconds)} - ${formatTime(finishSeconds)}"
    }
}