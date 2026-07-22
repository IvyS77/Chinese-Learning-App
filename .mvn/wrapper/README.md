# ChineseLearningApp Backend

一个基于 Spring Boot 的中文学习应用后端最小版本，当前已实现用户模块基础闭环：注册、登录、参数校验、统一异常处理与密码加密。

A minimal Spring Boot backend for a Chinese learning app.  
Current scope includes user registration, login, validation, global exception handling, and password encryption.

---

## Tech Stack

- Java 17
- Spring Boot 4.1.0
- Spring Web MVC
- Spring Data JPA
- Spring Security (BCrypt)
- H2 Database (in-memory)
- Maven

---

## Run Project

```bash
mvn clean spring-boot:run
```

默认地址 / Default base URL:

`http://127.0.0.1:8080`

---

## API Quick Test

### 1) Ping

```bash
curl -i http://127.0.0.1:8080/api/users/ping
```

Expected:
- HTTP 200
- `User API is working!`

---

### 2) Signup

```bash
curl -i -X POST http://127.0.0.1:8080/api/users/signup \
  -H "Content-Type: application/json" \
  -d '{"email":"ivy@test.com","password":"123456","displayName":"Ivy"}'
```

Expected:
- HTTP 200
- JSON message: `Signup success`

---

### 3) Login

```bash
curl -i -X POST http://127.0.0.1:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{"email":"ivy@test.com","password":"123456"}'
```

Expected:
- HTTP 200
- JSON message: `Login success`

---

### 4) Validation Error Example (Invalid Email)

```bash
curl -i -X POST http://127.0.0.1:8080/api/users/signup \
  -H "Content-Type: application/json" \
  -d '{"email":"abc","password":"123456","displayName":"Ivy"}'
```

Expected:
- HTTP 400
- JSON message like: `email: Email format is invalid`

---

## Security Notes

- Password is stored using BCrypt hash (`PasswordEncoder`).
- `/api/users/**` is currently set to `permitAll()` for development testing.
- H2 is in-memory, so data resets after restart.

---

## Current Response Style

Error responses are unified in JSON format:

```json
{
  "timestamp": "2026-07-22T19:43:01.407053",
  "status": 400,
  "error": "Bad Request",
  "message": "email: Email format is invalid"
}
```

---

## Next Steps

- Add JWT authentication
- Add refresh token flow
- Connect to MySQL persistent storage
- Add unit/integration tests
- Add API documentation (Swagger/OpenAPI)