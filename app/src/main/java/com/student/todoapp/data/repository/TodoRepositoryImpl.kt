package com.student.todoapp.data.repository

import com.student.todoapp.data.local.TodoDao
import com.student.todoapp.data.model.toDomain
import com.student.todoapp.data.model.toEntity
import com.student.todoapp.domain.model.TodoItem
import com.student.todoapp.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Реализация репозитория в слое Data.
 * Реализует интерфейс из Domain — зависимость направлена внутрь.
 */
class TodoRepositoryImpl @Inject constructor(
    private val dao: TodoDao
) : TodoRepository {

    override fun getAllTodos(): Flow<List<TodoItem>> =
        dao.getAllTodos().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun getTodoById(id: Long): TodoItem? =
        dao.getTodoById(id)?.toDomain()

    override suspend fun insertTodo(todo: TodoItem) =
        dao.insertTodo(todo.toEntity())

    override suspend fun updateTodo(todo: TodoItem) =
        dao.updateTodo(todo.toEntity())

    override suspend fun deleteTodo(todo: TodoItem) =
        dao.deleteTodo(todo.toEntity())

    override suspend fun deleteCompletedTodos() =
        dao.deleteCompletedTodos()
}
