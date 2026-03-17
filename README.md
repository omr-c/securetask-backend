

# SecureTask - Enterprise Grade Task Management API

SecureTask is a high-performance, stateless RESTful API built with **Spring Boot 3.x** and **Java 21**. It implements a robust security layer using **JWT (JSON Web Tokens)** to ensure secure data isolation and authorized access.

## 🏗 System Architecture

The project follows a clean layered architecture, ensuring separation of concerns and high maintainability.

```mermaid
graph TD
    A[Client - Postman/Frontend] -->|Request + JWT| B[Spring Security Filter]
    B -->|Validate Token| C[JwtService]
    C -->|Authorized| D[TaskController]
    D -->|Get/Save| E[TaskService]
    E -->|Extract User Context| F[UserRepository]
    E -->|Persistence| G[TaskRepository]
    F -->|Query| H[(MySQL Database)]
    G -->|Query| H

```

## 🚀 Key Features

* **Stateless Authentication**: Fully implemented JWT-based security flow using Spring Security 6.
* **Data Isolation**: Advanced multi-tenant logic; users can only interact with their own resources.
* **Enterprise Standards**: Controller-Service-Repository pattern.
* **Reliability**: Unit testing suite implemented with **JUnit 5** and **Mockito**.
* **Full Dockerization**: One-command deployment for both API and Database.

## 🛠 Tech Stack & Rationale

* **Spring Boot 3 & Java 21**: Leveraging the latest LTS features and performance.
* **Spring Security 6**: Enterprise-grade protection and custom Filter Chains.
* **MySQL 8.0**: Relational integrity for transactional data.
* **Docker & Docker Compose**: Environment consistency across development and production.
* **Lombok**: Reduced boilerplate to focus on core business logic.

## 🚦 Getting Started

### Prerequisites

* Docker & Docker Compose installed.
* (Optional) OpenJDK 21 if running outside Docker.

### Running with Docker (Recommended)

This will spin up both the MySQL database and the API automatically:

```bash
  docker-compose up --build
```

The API will be accessible at `http://localhost:8080`.

## 📌 API Endpoints

### Authentication

| Method | Endpoint | Description | Access |
| --- | --- | --- | --- |
| POST | `/api/v1/auth/register` | User Registration | Public |
| POST | `/api/v1/auth/authenticate` | User Login & JWT Issuance | Public |

### Tasks

| Method | Endpoint | Description | Access |
| --- | --- | --- | --- |
| GET | `/api/v1/tasks` | List User Tasks | Private (JWT) |
| POST | `/api/v1/tasks` | Create New Task | Private (JWT) |

## 🧪 Testing

To run the automated test suite and verify business logic:

```bash
  ./mvnw test
```

---

Developed by **Omar** - Tech Lead & Software Architect

