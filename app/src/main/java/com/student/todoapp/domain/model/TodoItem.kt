package com.student.todoapp.domain.model

import java.time.LocalDateTime

/**
 * Domain-модель задачи.
 * Слой Domain НЕ зависит от Android, Room или других фреймворков.
 *
 */
data class TodoItem(
    val id: Long = 0,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val priority: Priority = Priority.MEDIUM,
    val createdAt: LocalDateTime = LocalDateTime.now()
)

enum class Priority {
    LOW, MEDIUM, HIGH
}
