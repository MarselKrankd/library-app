# Информационная подсистема учета выдачи книг в библиотеке

Курсовой проект, **вариант 27**. Java EE веб-приложение на Spring Boot 3 (Jakarta EE) + PostgreSQL.

## Модель данных

- **Author** — авторы (без FK)
- **Reader** — читатели (без FK)
- **Book** — книги (FK → Author)
- **Delivery** — журнал выдачи (FK → Book, FK → Reader)

## Стек

- Java 21, Spring Boot 3.3
- Spring Data JPA (Hibernate), PostgreSQL
- Spring Security (форменная аутентификация, защита запросов, method-level через `@PreAuthorize`)
- Thymeleaf
- JUnit 5, Mockito, MockMvc, H2 (для тестов)
- Maven (через `mvnw`)

## Запуск

### 1. PostgreSQL

Создайте БД:

```sql
CREATE DATABASE library_db;
```

Подключение настроено в `src/main/resources/application.yml` (по умолчанию `postgres/postgres`). Поменяйте при необходимости.

### 2. Сборка и запуск

```powershell
.\mvnw spring-boot:run
```

или соберите jar:

```powershell
.\mvnw clean package
java -jar target\library-app-1.0.0.jar
```

Откройте http://localhost:8080

### 3. Учётные записи (создаются при первом запуске)

- `admin` / `admin` — полный доступ (CRUD по всем сущностям)
- `user` / `user` — только просмотр + работа с журналом выдачи

## Тесты

```powershell
.\mvnw test
```

- **Модульные** — `src/test/java/.../service/*Test.java` (Mockito)
- **Интеграционные** — `src/test/java/.../repository/*IT.java`, `src/test/java/.../controller/*IT.java` (Spring Boot Test + MockMvc + H2)

## Безопасность

1. **Аутентификация** — форменная (Spring Security `formLogin`), пароли хранятся в виде BCrypt-хешей.
2. **Защита веб-запросов** — URL-маппинги в `SecurityConfig`: операции CRUD-записи только для `ROLE_ADMIN`.
3. **Method-level security** — `@PreAuthorize` на методах сервисов.

## Структура

```
src/main/java/com/example/library/
├── LibraryApplication.java
├── config/        — SecurityConfig, EntityConvertersConfig, DataInitializer
├── controller/    — HomeController + по 1 на сущность
├── entity/        — JPA-сущности
├── repository/    — Spring Data JPA репозитории
└── service/       — бизнес-слой с @PreAuthorize
```
