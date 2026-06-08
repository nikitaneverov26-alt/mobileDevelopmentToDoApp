package com.student.todoapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room Entity — это Data Transfer Object для базы данных.
 * Слой Data знает про Room, Domain — нет.
 */
@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val priority: String, // хранится как строка в БД
    val createdAt: String  // LocalDateTime.toString()
)
