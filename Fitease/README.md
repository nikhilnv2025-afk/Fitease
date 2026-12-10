# Fitease

Fitease is a Spring Boot REST API for managing users, fitness activities, and activity recommendations.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven

## Prerequisites

- JDK 27
- PostgreSQL
- Maven (or the included Maven Wrapper)

## Database Configuration

Create a PostgreSQL database named `Fitease` and add your local database settings to a `.env` file in the project root. The file is ignored by Git. Use `DB_URL` to override the default connection URL if needed.

## Running the Project

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The API will be available at `http://localhost:8080`.

## Main API Routes

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/auth/register` | Register a user |
| `GET` | `/api/auth/readall` | Read users |
| `POST` | `/api/activity/create` | Create an activity |
| `GET` | `/api/activity/read` | Read activities |
| `POST` | `/api/activity/edit/{id}` | Update an activity |
| `DELETE` | `/api/activity/delete/{id}` | Delete an activity |
| `POST` | `/api/recommendation/generate` | Generate a recommendation |
| `GET` | `/api/recommendation/all` | Read all recommendations |
