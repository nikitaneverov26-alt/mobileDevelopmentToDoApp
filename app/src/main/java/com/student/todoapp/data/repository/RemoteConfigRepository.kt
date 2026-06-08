package com.student.todoapp.data.repository

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.remoteConfigSettings
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Firebase Remote Config
 * Позволяет менять настройки приложения без обновления APK.
 */
@Singleton
class RemoteConfigRepository @Inject constructor() {

    private val remoteConfig = FirebaseRemoteConfig.getInstance()

    init {
        val settings = remoteConfigSettings {
            minimumFetchIntervalInSeconds = 0 // для разработки — без кэша
        }
        remoteConfig.setConfigSettingsAsync(settings)
        remoteConfig.setDefaultsAsync(mapOf(
            "welcome_message" to "Добро пожаловать в Todo App!"
        ))
        // Получаем актуальные значения из Firebase
        remoteConfig.fetchAndActivate()
    }

    fun getWelcomeMessage(): String {
        return remoteConfig.getString("welcome_message")
    }
}
