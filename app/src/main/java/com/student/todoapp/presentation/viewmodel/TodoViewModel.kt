package com.student.todoapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.student.todoapp.domain.model.Priority
import com.student.todoapp.domain.model.TodoItem
import com.student.todoapp.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TodoViewModel @Inject constructor(
    private val getAllTodosUseCase: GetAllTodosUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase,
    private val clearCompletedTodosUseCase: ClearCompletedTodosUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    init {
        loadTodos()
    }

    private fun loadTodos() {
        viewModelScope.launch {
            getAllTodosUseCase()
                .onStart { _uiState.update { it.copy(isLoading = true) } }
                .catch { e ->
                    // КРАШЛИТИКА: логируем ошибку загрузки
                    FirebaseCrashlytics.getInstance().recordException(e)
                    _uiState.update { it.copy(error = e.message, isLoading = false) }
                }
                .collect { todos ->
                    _uiState.update {
                        it.copy(todos = todos, isLoading = false, error = null)
                    }
                }
        }
    }

    fun addTodo(title: String, description: String, priority: Priority) {
        viewModelScope.launch {
            try {
                addTodoUseCase(
                    TodoItem(title = title, description = description, priority = priority)
                )
                // КРАШЛИТИКА: кастомное событие — задача добавлена
                FirebaseCrashlytics.getInstance().log("Todo added: $title, priority: $priority")

            } catch (e: IllegalArgumentException) {
                // КРАШЛИТИКА: handled ошибка — пустое название
                FirebaseCrashlytics.getInstance().recordException(e)
                _uiState.update { it.copy(error = e.message) }
            }
        }
    }

    fun toggleTodo(todo: TodoItem) {
        viewModelScope.launch {
            toggleTodoUseCase(todo)
            // КРАШЛИТИКА: логируем изменение статуса
            FirebaseCrashlytics.getInstance().log("Todo toggled: ${todo.title}, completed: ${!todo.isCompleted}")
        }
    }

    fun deleteTodo(todo: TodoItem) {
        viewModelScope.launch {
            deleteTodoUseCase(todo)
        }
    }

    fun clearCompleted() {
        viewModelScope.launch {
            clearCompletedTodosUseCase()
        }
    }

    fun dismissError() {
        _uiState.update { it.copy(error = null) }
    }
}

data class TodoUiState(
    val todos: List<TodoItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
