package com.example.week4.model

data class TasksUIState(
    val tasks: List<Task> = emptyList(),
    val visibleTasks: List<Task> = emptyList(),
    val selectedTask: Task? = null,
    val addTaskFlag: Boolean = false,
    val error: String? = null,
    val filter: TodoFilter = TodoFilter.ALL,
    val sort: Boolean = false
)

enum class TodoFilter {
    ALL, ACTIVE, COMPLETED
}
