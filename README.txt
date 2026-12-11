Лабораторная работа 8
Откройте эту папку отдельно в Android Studio. Gradle JVM 21.
Android SDK Platform 36; минимальная версия устройства Android 24.
Путь SDK указан в local.properties. После переноса на другой компьютер исправьте этот путь.

Сборка: bash gradlew assembleDebug
Локальные тесты: bash gradlew testDebugUnitTest
Проверка кода: bash gradlew lintDebug
UI-тесты: bash gradlew connectedDebugAndroidTest (нужен эмулятор)
Альтернативный запуск UI-тестов:
bash gradlew assembleDebug assembleDebugAndroidTest
Установите app/build/outputs/apk/debug/app-debug.apk и тестовый APK через adb install -r.
Запустите adb shell am instrument -w -r <applicationId>.test/androidx.test.runner.AndroidJUnitRunner

Папки: verification - реальные протоколы; screenshots - снимки эмулятора.
Локальные unit-тесты не обращаются к публичным API.

Race Tracker доработан из starter по ссылке 35 методички. UI и ресурсы Google сохранены.
RaceParticipant.run использует suspend/delay; два launch внутри coroutineScope идут одновременно.
LaunchedEffect входит в композицию только при Start. Pause/Reset удаляют его, отменяя дочерние корутины.
Reset обнуляет прогресс. Пауза сохраняет прогресс для продолжения.
По учебному starter поворот пересоздает состояние гонки: remember не является постоянным хранилищем.
Тесты с runTest проверяют шаг, финиш, отмену/продолжение, одновременный запуск и предел 100%.

Сообщения отмены выводятся с тегом RaceParticipant. Логгер передается из UI в RaceParticipant, чтобы класс можно было тестировать на JVM без подмены Android Log. CancellationException всегда выбрасывается повторно.
