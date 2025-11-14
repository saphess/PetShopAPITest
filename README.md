# PetShopAPITest

Проект автоматизации тестирования API для PetStore (https://petstore.swagger.io).

## Что реализовано

Автоматизированные тесты для REST API PetStore, покрывающие основные функции:
- Управление питомцами и загрузка их изображений
- Работа с заказами 
- Управление пользователями

## Используемые фреймворки

- **Java 11+**
- **JUnit 5** 
- **REST Assured** - для работы с REST API
- **Allure Report** - для генерации отчетов
- **Lombok** - для сокращения объема кода
- **Faker** - для генерации тестовых данных
- **JSON Schema Validator** - для работы с JSON

## Запуск тестов

### Предварительные требования
- Java 11 или выше
- Gradle

### Базовый запуск
```bash
# Очистка и запуск всех тестов
./gradlew clean test

# Запуск конкретного тестового класса
./gradlew clean test --tests "TestPet"

# Запуск конкретного теста
./gradlew clean test --tests "TestPet.shouldCreateNewPet"
```
### Генерация Allure - отчета
```bash
# 1. Запустить тесты
./gradlew clean test

# 2. Сгенерировать отчет
./gradlew allureReport

# 3. Открыть отчет в браузере
./gradlew allureServe
```