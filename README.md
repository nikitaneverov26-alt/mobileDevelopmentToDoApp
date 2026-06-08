# 📋 Todo App — Семестровая работа

Простое приложение для управления задачами на **Jetpack Compose**.

## Описание приложения

Позволяет создавать задачи с приоритетами (высокий/средний/низкий), отмечать их выполненными и удалять. Фоновая задача автоматически очищает выполненные задачи раз в 24 часа.

---

## Скриншоты

> Добавьте скриншоты после запуска на эмуляторе:
> - Список задач
> - Диалог добавления
> - Прогресс-бар выполнения
> - Экран "О приложении" (XML + Compose)

---

## 🗂 Структура проекта

```
TodoApp/
├── core/                          # Gradle модуль 2: общие утилиты
│   └── src/main/.../core/Utils.kt
└── app/                           # Gradle модуль 1: основное приложение
    └── src/main/java/com/student/todoapp/
        ├── data/                  # Слой Data
        │   ├── local/             # Room: Entity, DAO, Database
        │   ├── model/             # Маппер DTO → Domain
        │   └── repository/        # Реализация репозитория
        ├── domain/                # Слой Domain
        │   ├── model/             # Доменные модели
        │   ├── repository/        # Интерфейс репозитория
        │   └── usecase/           # Use Cases
        ├── presentation/          # Слой Presentation
        │   ├── viewmodel/         # ViewModel
        │   └── ui/
        │       ├── screens/       # Экраны
        │       └── components/    # Переиспользуемые компоненты
        ├── di/                    # Hilt DI модули
        ├── workers/               # WorkManager Worker
        └── services/              # BroadcastReceiver
```

---

## ✅ Обязательные критерии (где найти в коде)

### 1. Чистая архитектура (8 б)
- **Слои**: `data/`, `domain/`, `presentation/` — три изолированных пакета
- **Use Cases**: `domain/usecase/TodoUseCases.kt` — 5 изолированных Use Case'ов
- **Маппинг DTO → Domain**: `data/model/TodoMapper.kt`
- **Зависимости внутрь**: `domain/repository/TodoRepository.kt` — интерфейс в Domain, реализация в Data
- **DI (Hilt)**: `di/AppModule.kt`
- **2 модуля Gradle**: `:app` и `:core` (`settings.gradle.kts`)

### 2. Фоновые задачи и сервисы (6 б)
- **WorkManager**: `workers/CleanupWorker.kt` — периодическая задача каждые 24ч
- **Constraints**: `CleanupWorker.buildRequest()` — ограничение по заряду батареи
- **BroadcastReceiver**: `services/BootReceiver.kt` — переназначает задачу после reboot
- **Регистрация в манифесте**: `AndroidManifest.xml` → `<receiver>` с `BOOT_COMPLETED`

### 3. Анимации в Jetpack Compose (4 б)
- **AnimatedVisibility**: `screens/TodoListScreen.kt` — кнопка удаления, пустой экран, карточки списка
- **animateFloatAsState**: `screens/TodoListScreen.kt` — плавная анимация прогресс-бара
- **animateColorAsState**: `components/TodoItemCard.kt` — плавная смена цвета карточки при выполнении

### 4. XML разметка и интеграция Compose (4 б)
- **XML layout**: `res/layout/activity_about.xml` — экран со стандартным XML Toolbar
- **ComposeView в XML**: там же — `<androidx.compose.ui.platform.ComposeView>` встроен в XML
- **Activity**: `screens/AboutActivity.kt` — использует ViewBinding + setContent в ComposeView
- **Обоснование**: Toolbar сделан в XML для интеграции с AppCompat ActionBar, контент — в Compose

### 5. Gradle: конфигурация сборок (4 б)
- **buildTypes** (debug/release): `app/build.gradle.kts` → блок `buildTypes`
- **productFlavors** (free/pro): там же → блок `productFlavors` — разные `applicationId`, `MAX_TODOS`, `IS_PRO`
- **ProGuard/R8 в release**: `proguard-rules.pro` + `isMinifyEnabled = true`

### 6. Качество кода и UX (4 б)
- Состояние загрузки: `TodoListScreen.kt` → `CircularProgressIndicator`
- Обработка ошибок: `TodoViewModel.kt` → `catch { }` + диалог ошибки
- Пустое состояние: `TodoListScreen.kt` → экран-заглушка с эмодзи
- Читаемый код: комментарии на каждом слое с объяснением архитектуры

---

## 🚀 Сборка и запуск

```bash
# Free Debug вариант
./gradlew :app:assembleFreeDebug

# Pro Release вариант
./gradlew :app:assembleProRelease
```

## Технологии

| Библиотека | Версия | Назначение |
|---|---|---|
| Jetpack Compose | BOM 2024.09 | UI |
| Hilt | 2.52 | DI |
| Room | 2.6.1 | Локальная БД |
| WorkManager | 2.9.1 | Фоновые задачи |
| Navigation Compose | 2.8.2 | Навигация |
