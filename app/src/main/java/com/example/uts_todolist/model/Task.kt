package com.example.uts_todolist.model

import java.time.LocalDateTime

data class Task(
    val id: Long = System.currentTimeMillis(),
    val title: String,
    val deadline: LocalDateTime,
    val isCompleted: Boolean = false
)
