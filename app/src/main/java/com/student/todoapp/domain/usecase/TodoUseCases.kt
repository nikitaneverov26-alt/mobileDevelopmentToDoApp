package com.student.todoapp.domain.usecase

import com.student.todoapp.domain.model.TodoItem
import com.student.todoapp.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use Case: Получить все задачи.
 *
 */
class GetAllTodosUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    operator fun invoke(): Flow<List<TodoItem>> = repository.getAllTodos()
}

/**
 * Use Case: Добавить новую задачу.
 * Содержит бизнес-логику валидации.
 */
class AddTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(todo: TodoItem) {
        if (todo.title.isBlank()) {
            throw IllegalArgumentException("Название задачи не может быть пустым")
        }
        repository.insertTodo(todo)
    }
}

/**
 * Use Case: Переключить статус выполнения задачи.
 */
class ToggleTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(todo: TodoItem) {
        repository.updateTodo(todo.copy(isCompleted = !todo.isCompleted))
    }
}

/**
 * Use Case: Удалить задачу.
 */
class DeleteTodoUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(todo: TodoItem) {
        repository.deleteTodo(todo)
    }
}

/**
 * Use Case: Очистить выполненные задачи.
 */
class ClearCompletedTodosUseCase @Inject constructor(
    private val repository: TodoRepository
) {
    suspend operator fun invoke() {
        repository.deleteCompletedTodos()
    }
}
