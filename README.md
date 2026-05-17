# 📝 Todo API

A RESTful CRUD API for managing tasks, built with Java 21, Spring Boot, PostgreSQL, and Docker.

## 🛠️ Tech Stack

| Technology | Version |
|------------|---------|
| Java | 21 |
| Spring Boot | Latest |
| PostgreSQL | Latest |
| Docker | Compose |
| Swagger (OpenAPI) | 3.1 |

## 🏗️ Project Structure

```
src/
└── main/
    └── java/com/todo/
        ├── controller/   # TaskController
        ├── model/        # Task entity
        ├── repository/   # TaskRepository
        └── service/      # TaskService
```

## 🚀 Getting Started

### Prerequisites
- Docker & Docker Compose installed

### Run the project

```bash
git clone https://github.com/mohamed-elsyed/Todo.git
cd Todo
docker compose up
```

The API will be available at: `http://localhost:8080`

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/tasks` | Get all tasks |
| `POST` | `/tasks` | Create a new task |
| `PUT` | `/tasks/{id}` | Update a task |
| `DELETE` | `/tasks/{id}` | Delete a task |

## 📖 API Documentation

Swagger UI is available at:
```
http://localhost:8080/swagger-ui/index.html
```

OpenAPI JSON:
```
http://localhost:8080/v3/api-docs
```
