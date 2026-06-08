package com.student.todoapp.core

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Общие утилиты, используемые в нескольких модулях.
 * Этот модуль демонстрирует разбивку проекта на несколько Gradle-модулей.
 */
object DateUtils {
    private val formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")

    fun formatDateTime(dateTime: LocalDateTime): String {
        return dateTime.format(formatter)
    }

    fun now(): LocalDateTime = LocalDateTime.now()
}

/**
 * Статусы результата операций — общие для всего приложения.
 */
sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error(val message: String) : Result<Nothing>()
    object Loading : Result<Nothing>()
}
