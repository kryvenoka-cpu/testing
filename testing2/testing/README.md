# Практична робота № 3 — Інтеграційні тести

**ПІБ:** _[ВПИШІТЬ ПРІЗВИЩЕ ТА ІМ'Я]_  
**Група:** _[ВПИШІТЬ ГРУПУ]_  
**Посилання на персональний Kibit-репозиторій:** _[ВСТАВТЕ ПОСИЛАННЯ ПІСЛЯ PUSH]_

## Мета роботи

Закріплення навичок створення інтеграційних тестів із використанням параметризації та патерну Arrange-Act-Assert (AAA).

## Структура проєкту

```text
testing/
├── pom.xml
├── README.md
├── TEST-RESULTS.md
└── src/
    ├── main/java/ua/edu/kibit/
    │   └── FileService.java
    └── test/java/ua/edu/kibit/
        └── FileServiceIntegrationTest.java
```

## Реалізовані інтеграційні тести

У файлі `src/test/java/ua/edu/kibit/FileServiceIntegrationTest.java` реалізовано:

1. `fileExists_whenFileNameIsInvalid_thenThrowIllegalArgumentException(String fileName)` — параметризований тест, який перевіряє, що некоректні значення імені файлу призводять до `IllegalArgumentException`.
2. `fileExists_whenFileExists_thenReturnTrue()` — інтеграційний тест, який створює реальний файл у тимчасовій директорії та перевіряє, що метод повертає `true`.
3. `fileExists_whenFileDoesNotExist_thenReturnFalse()` — інтеграційний тест, який перевіряє, що для відсутнього файлу метод повертає `false`.

Для інтеграційних тестів використовується реальна файлова система через тимчасову директорію JUnit `@TempDir`.

## Вимоги

- JDK 17 або новіше
- Maven 3.8 або новіше

## Запуск тестів

З кореневої папки проєкту (`testing`) виконати:

```bash
mvn test
```

Очікуваний результат — усі тести проходять без помилок:

```text
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Перед здачею в Google Classroom

1. Заповнити ПІБ, групу та посилання на репозиторій у цьому README.
2. Переконатися, що `mvn test` завершується з `BUILD SUCCESS`.
3. Додати код у git та запушити його в персональний Kibit-репозиторій у папку `testing`.
4. У Google Classroom обов'язково додати посилання на поточне рішення в персональному Kibit-репозиторії.
