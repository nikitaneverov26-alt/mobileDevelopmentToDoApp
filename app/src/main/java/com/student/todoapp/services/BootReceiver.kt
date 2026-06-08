package com.student.todoapp.services

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.WorkManager
import com.student.todoapp.workers.CleanupWorker

/**
 * BroadcastReceiver
 * При перезагрузке устройства переподписывает WorkManager-задачу.
 * Зарегистрирован в AndroidManifest с action BOOT_COMPLETED.
 */
class BootReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            Log.d("BootReceiver", "Device rebooted — restarting WorkManager tasks")

            // Переназначаем фоновую задачу очистки после перезагрузки
            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                CleanupWorker.WORK_NAME,
                ExistingPeriodicWorkPolicy.UPDATE,
                CleanupWorker.buildRequest()
            )
        }
    }
}
