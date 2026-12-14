# Playlist Maker

Playlist Maker — учебное Android-приложение для поиска музыки, сохранения избранных треков и создания плейлистов. Приложение написано на Kotlin с использованием Jetpack Compose: поиск выполняется через iTunes Search API, избранное и плейлисты хранятся в Room, история поиска — в DataStore. Поддерживается выбор обложки плейлиста.

## Версии и требования

- **Android Studio:** Quail 4 | 2026.1.4
- **Kotlin:** 2.2.10
- **Android Gradle Plugin:** 9.4.1
- **Gradle:** 9.6.0 (wrapper)
- **SDK:** compileSdk 37 (minorApiLevel 1), targetSdk 37, minSdk 29 (Android 10)
- **Java:** исходный код компилируется с `sourceCompatibility`/`targetCompatibility = 11`; Gradle использует JDK 25, закреплённый в `gradle-daemon-jvm.properties`

Для поиска нужен доступ к интернету. Минимальная версия Android для запуска приложения — 10 (API 29).

## Сборка

### В Android Studio

1. Откройте папку проекта в Android Studio.
2. Дождитесь завершения Gradle Sync и установите Android SDK Platform 37, если Android Studio предложит это сделать.
3. Подключите эмулятор или устройство с API 29+ и нажмите **Run**.

### В командной строке

Из корня проекта.

```powershell
# Windows
.\gradlew.bat :app:assembleDebug
```

```bash
# macOS / Linux
./gradlew :app:assembleDebug
```

Готовый APK появится по пути `app/build/outputs/apk/debug/app-debug.apk`.

Установка на подключённый эмулятор или устройство:

```powershell
.\gradlew.bat :app:installDebug
```

Или вручную через ADB:

```powershell
adb install -r app\build\outputs\apk\debug\app-debug.apk
adb shell am start -n com.example.playlist_maker_android_stolbunovilya/.ui.activity.MainActivity
```

## Проверка

```powershell
.\gradlew.bat :app:lintDebug
```
