# Kotlin и Jetpack Compose — модуль 3

Главный экран Catlin показывает счётчик, прокручиваемый каталог и кнопки перехода к описанию модуля и TodoList. При достаточной ширине окна каталог и элементы управления располагаются в двух колонках.

TodoList загружает три задачи из `app/src/main/assets/todos.json`. Чекбокс обновляет статус в памяти приложения. Нажатие на название открывает описание и текущий статус.

## Сборка и проверка

Откройте проект в Android Studio с Android SDK 35 и JDK 17. Запустите конфигурацию `app` на устройстве или эмуляторе API 26+.

```sh
./gradlew assembleDebug testDebugUnitTest
./gradlew connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.mrmagnusneo.catlin.TodoUiTest
```

В Logcat выберите тег `CatlinLifecycle`. Чтобы проверить пересоздание Activity, увеличьте счётчик, поверните устройство и сравните значение до и после поворота. Для проверки сворачивания выйдите на домашний экран Android и вернитесь к приложению.

Исходный код и тесты модуля 2 доступны в ветке [main](https://github.com/MrMagnusneo/catlin/tree/main).
