# Правила ProGuard / R8 для release-сборки
# ✅ КРИТЕРИЙ: ProGuard / R8 в release

# Сохраняем Room entities и DAOs
-keep class com.student.todoapp.data.local.** { *; }

# Сохраняем Hilt-генерируемые классы
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }

# Сохраняем Kotlin coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}

# Сохраняем BuildConfig
-keep class com.student.todoapp.BuildConfig { *; }
