# Результат перевірки інтеграційних тестів

**Команда запуску:** `mvn test`  
**Дата перевірки:** 2026-11-27  
**Середовище:** OpenJDK 17.0.21.1, Apache Maven 3.9.9, Windows 11 x64

## Підсумок

```text
Running ua.edu.kibit.FileServiceIntegrationTest
Tests run: 8, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

## Перевірені сценарії

- Некоректні імена файлів (`null`, порожній рядок, пробіли, `.`/`..`, шлях із роздільником) призводять до `IllegalArgumentException`.
- Для реально створеного файлу метод `fileExists` повертає `true`.
- Для відсутнього файлу метод `fileExists` повертає `false`.
