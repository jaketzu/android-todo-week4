package com.example.week4.model

import java.util.Calendar
import java.util.Date
import java.util.UUID

data class Task(
    val id: UUID = UUID.randomUUID(),
    val title: String,
    val description: String = "",
    val priority: Priority = Priority.LOW,
    val dueDate: Date = Calendar.getInstance().time,
    val done: Boolean = false
) {
    enum class Priority {
        LOW,
        MEDIUM,
        HIGH
    }
}
