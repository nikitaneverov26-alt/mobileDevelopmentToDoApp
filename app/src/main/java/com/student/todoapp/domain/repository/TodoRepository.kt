package com.student.todoapp.domain.repository

import com.student.todoapp.domain.model.TodoItem
import kotlinx.coroutines.flow.Flow

/**
 * Интерфейс репозитория в слое Domain.
 * Domain знает только этот интерфейс — реализация в слое Data.
 * Зависимости направлены только внутрь (Domain ← Data реализует Domain).
 */
interface TodoRepository {
    fun getAllTodos(): Flow<List<TodoItem>>
    suspend fun getTodoById(id: Long): TodoItem?
    suspend fun insertTodo(todo: TodoItem)
    suspend fun updateTodo(todo: TodoItem)
    suspend fun deleteTodo(todo: TodoItem)
    suspend fun deleteCompletedTodos()
}
