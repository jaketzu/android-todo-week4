package com.example.week4.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.week4.model.Task
import com.example.week4.model.TasksUIState
import com.example.week4.model.TodoFilter
import com.example.week4.model.mockData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

class TaskViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(TasksUIState())
    val uiState: StateFlow<TasksUIState> = _uiState.asStateFlow()

    init {
        loadTasks()
    }

    private fun loadTasks() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(tasks = mockData())
                sortAndFilter(_uiState.value.filter, _uiState.value.sort)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = e.message
                )
            }
        }
    }

    fun openAddDialog() {
        _uiState.value = _uiState.value.copy(
            addTaskFlag = true
        )
    }

    fun addTask(task: Task) {
        _uiState.value = _uiState.value.copy(
            tasks = _uiState.value.tasks + task
        )

        sortAndFilter(_uiState.value.filter, _uiState.value.sort)

        closeAddDialog()
    }

    fun closeAddDialog() {
        _uiState.value = _uiState.value.copy(
            addTaskFlag = false
        )
    }

    fun selectTask(task: Task) {
        _uiState.value = _uiState.value.copy(
            selectedTask = task
        )
    }

    fun updateTask(updatedTask: Task) {
        _uiState.value = _uiState.value.copy(
            tasks = _uiState.value.tasks.map { task ->
                if (task.id == updatedTask.id) updatedTask else task
            })

        _uiState.value = _uiState.value.copy(
            selectedTask = null
        )

        sortAndFilter(_uiState.value.filter, _uiState.value.sort)
    }

    fun closeEditTaskDialog() {
        _uiState.value = _uiState.value.copy(
            selectedTask = null
        )
    }

    fun toggleDone(id: UUID) {
        _uiState.value = _uiState.value.copy(
            tasks = _uiState.value.tasks.map { task ->
                if (task.id == id) {
                    task.copy(done = !task.done)
                } else {
                    task
                }
            })

        sortAndFilter(_uiState.value.filter, _uiState.value.sort)
    }

    fun removeTask(id: UUID) {
        _uiState.value = _uiState.value.copy(
            tasks = _uiState.value.tasks.filter { it.id != id })

        sortAndFilter(_uiState.value.filter, _uiState.value.sort)
    }

    fun updateFilter() {
        _uiState.value = _uiState.value.copy(
            filter = when (_uiState.value.filter) {
                TodoFilter.ALL -> TodoFilter.ACTIVE
                TodoFilter.ACTIVE -> TodoFilter.COMPLETED
                else -> TodoFilter.ALL
            }
        )

        sortAndFilter(_uiState.value.filter, _uiState.value.sort)
    }

    fun updateSortType() {
        _uiState.value = _uiState.value.copy(
            sort = !_uiState.value.sort
        )

        sortAndFilter(_uiState.value.filter, _uiState.value.sort)
    }

    fun sortAndFilter(filterType: TodoFilter, sortType: Boolean) {
        _uiState.value = _uiState.value.copy(
            visibleTasks = when (filterType) {
                TodoFilter.ACTIVE -> _uiState.value.tasks.filter { !it.done }
                TodoFilter.COMPLETED -> _uiState.value.tasks.filter { it.done }
                else -> _uiState.value.tasks
            })

        _uiState.value =
            _uiState.value.copy(visibleTasks = if (!sortType) _uiState.value.visibleTasks.sortedBy { it.dueDate } else _uiState.value.visibleTasks.sortedByDescending { it.dueDate })
    }

    fun closeError() {
        _uiState.value = _uiState.value.copy(
            error = null
        )
    }
}