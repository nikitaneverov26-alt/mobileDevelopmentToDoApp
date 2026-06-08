package com.student.todoapp.data.model

import com.student.todoapp.data.local.TodoEntity
import com.student.todoapp.domain.model.Priority
import com.student.todoapp.domain.model.TodoItem
import java.time.LocalDateTime

/**
 * Маппинг DTO (TodoEntity) ↔ Domain (TodoItem).
 * Слой Data отвечает за преобразование данных.
 */
fun TodoEntity.toDomain(): TodoItem = TodoItem(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted,
    priority = Priority.valueOf(priority),
    createdAt = LocalDateTime.parse(createdAt)
)

fun TodoItem.toEntity(): TodoEntity = TodoEntity(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted,
    priority = priority.name,
    createdAt = createdAt.toString()
)
