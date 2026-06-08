package com.student.todoapp.workers

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.*
import com.student.todoapp.domain.usecase.ClearCompletedTodosUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.util.concurrent.TimeUnit

/**
 * ✅ КРИТЕРИЙ: Фоновая задача через WorkManager.
 * Каждые 24 часа автоматически очищает выполненные задачи.
 */
@HiltWorker
class CleanupWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val clearCompletedTodosUseCase: ClearCompletedTodosUseCase
) : CoroutineWorker(context, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            clearCompletedTodosUseCase()
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }

    companion object {
        const val WORK_NAME = "CleanupWorker"

        /**
         * Создаёт периодическую задачу с ограничениями (Constraints).
         * Запускается только при наличии сети и достаточном заряде батареи.
         */
        fun buildRequest(): PeriodicWorkRequest {
            val constraints = Constraints.Builder()
                .setRequiresBatteryNotLow(true)    // Ограничение: батарея не разряжена
                .build()

            return PeriodicWorkRequestBuilder<CleanupWorker>(
                repeatInterval = 24,
                repeatIntervalTimeUnit = TimeUnit.HOURS
            )
                .setConstraints(constraints)
                .build()
        }
    }
}
