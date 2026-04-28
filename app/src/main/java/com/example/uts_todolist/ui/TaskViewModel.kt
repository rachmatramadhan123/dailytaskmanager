package com.example.uts_todolist.ui

import androidx.lifecycle.ViewModel
import com.example.uts_todolist.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDateTime

enum class SortType {
    DEADLINE, STATUS
}

class TaskViewModel : ViewModel() {
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    private val _sortType = MutableStateFlow(SortType.DEADLINE)
    val sortType: StateFlow<SortType> = _sortType.asStateFlow()

    fun addTask(title: String, deadline: LocalDateTime) {
        val newTask = Task(title = title, deadline = deadline)
        _tasks.update { it + newTask }
    }

    fun deleteTask(task: Task) {
        _tasks.update { it.filter { t -> t.id != task.id } }
    }

    fun toggleTaskStatus(task: Task) {
        _tasks.update { list ->
            list.map { t ->
                if (t.id == task.id) t.copy(isCompleted = !t.isCompleted) else t
            }
        }
    }

    fun setSortType(type: SortType) {
        _sortType.value = type
    }

    val sortedTasks: List<Task>
        get() = when (_sortType.value) {
            SortType.DEADLINE -> _tasks.value.sortedBy { it.deadline }
            SortType.STATUS -> _tasks.value.sortedBy { it.isCompleted }
        }
}
