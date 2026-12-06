
# Habit Tracker API

REST API для отслеживания привычек, разработанное на Java и Spring Boot.

Приложение позволяет создавать привычки, отмечать их выполнение и отслеживать статистику.

## Технологии

- Java 17
- Spring Boot 4
- Spring Data JPA / Hibernate
- PostgreSQL
- Spring Security
- JWT (JSON Web Token)
- BCrypt
- Maven
- JUnit 5 / Mockito
- Swagger / OpenAPI

## Возможности

- Регистрация и авторизация пользователей
- Защита API с помощью JWT
- Создание, просмотр, изменение и удаление привычек
- Отметка выполнения привычек
- Получение истории выполнений
- Подсчёт текущей и лучшей серии выполнений
- Подсчёт общего количества выполнений
- Расчёт процента выполнения привычек
- Получение ежедневной и недельной статистики

## Запуск проекта

### 1. Требования

Для запуска понадобятся:

- JDK 17 или новее
- PostgreSQL
- Git

### 2. Клонирование репозитория

```bash
git clone https://github.com/drvvdev/habit-tracker.git
cd habit-tracker
```

### 3. Настройка PostgreSQL

Создайте базу данных:

```sql
CREATE DATABASE habit_tracker;
```

Настройки подключения находятся в файле:

`src/main/resources/application.yaml`

Для запуска необходимо настроить переменные окружения:

| Переменная | Назначение |
|---|---|
| `DB_PASSWORD` | Пароль пользователя PostgreSQL |
| `JWT_SECRET` | Секретный Base64-ключ для подписи JWT |

Секретные данные не следует сохранять в Git.

### 4. Запуск приложения

Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / macOS:

```bash
./mvnw spring-boot:run
```

Перед запуском убедитесь, что PostgreSQL работает, а переменные окружения заданы.

По умолчанию API доступно по адресу:

`http://localhost:8080`

## Авторизация

Для регистрации пользователя используется:

`POST /api/auth/register`

Для получения JWT-токена:

`POST /api/auth/login`

Пример тела запроса:

```json
{
  "username": "demo",
  "password": "example-password",
  "email": "demo@example.com"
}
```

После успешной авторизации сервер возвращает JWT-токен.

Для обращения к защищённым эндпоинтам необходимо передавать заголовок:

```http
Authorization: Bearer <JWT_TOKEN>
```

## Основные эндпоинты

### Привычки

| Метод | URL | Описание |
|---|---|---|
| GET | `/api/habits` | Получить все привычки |
| GET | `/api/habits/{id}` | Получить привычку по ID |
| POST | `/api/habits` | Создать привычку |
| PUT | `/api/habits/{id}` | Обновить привычку |
| DELETE | `/api/habits/{id}` | Удалить привычку |

### Выполнения

| Метод | URL | Описание |
|---|---|---|
| POST | `/api/habits/{habitId}/records` | Отметить выполнение привычки |
| GET | `/api/habits/{habitId}/records` | Получить историю выполнений |

### Статистика

| Метод | URL | Описание |
|---|---|---|
| GET | `/api/habits/{id}/stats` | Полная статистика привычки |
| GET | `/api/stats/daily` | Ежедневная статистика |
| GET | `/api/stats/week` | Недельная статистика |
| GET | `/api/stats/{habitId}/total` | Общее количество выполнений |
| GET | `/api/stats/{habitId}/current-streak` | Текущая серия |
| GET | `/api/stats/{habitId}/best-streak` | Лучшая серия |
| GET | `/api/stats/{habitId}/completion-rate` | Процент выполнения |

## Swagger UI

Интерактивная документация доступна после запуска приложения:

http://localhost:8080/swagger-ui/index.html

Для проверки защищённых запросов:

1. Выполните `POST /api/auth/login`.
2. Скопируйте JWT-токен из ответа.
3. Нажмите **Authorize** в Swagger.
4. Вставьте токен и подтвердите авторизацию.
5. Выполняйте запросы к защищённым эндпоинтам.

## Тестирование

Для запуска тестов в Windows:

```powershell
.\mvnw.cmd test
```

В проекте используются JUnit 5 и Mockito для проверки бизнес-логики и работы контроллеров.

Интеграционный тест запуска Spring Boot требует доступной PostgreSQL и настроенных переменных окружения.

## Структура проекта

```text
src/
├── main/
│   ├── java/com/drvvdev/habittracker/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── entity/
│   │   ├── exception/
│   │   ├── mapper/
│   │   ├── repository/
│   │   └── service/
│   └── resources/
│       └── application.yaml
└── test/
    └── java/com/drvvdev/habittracker/
```
