package com.student.todoapp.di

import android.content.Context
import androidx.room.Room
import com.student.todoapp.data.local.TodoDao
import com.student.todoapp.data.local.TodoDatabase
import com.student.todoapp.data.repository.TodoRepositoryImpl
import com.student.todoapp.domain.repository.TodoRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt модуль для предоставления зависимостей.
 * DI обеспечивает слабую связанность между слоями.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TodoDatabase =
        Room.databaseBuilder(
            context,
            TodoDatabase::class.java,
            "todo_database"
        ).build()

    @Provides
    fun provideTodoDao(database: TodoDatabase): TodoDao = database.todoDao()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindTodoRepository(
        impl: TodoRepositoryImpl
    ): TodoRepository
}
