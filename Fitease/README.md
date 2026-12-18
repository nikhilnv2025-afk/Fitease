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

Authentication requires a Base64-encoded `JWT_SECRET` that decodes to at least 32 bytes. Generate one with `openssl rand -base64 32` and add it to `.env`. Tokens expire after one hour by default; `JWT_EXPIRATION_MS` can override this. `CORS_ALLOWED_ORIGINS` is a comma-separated allowlist and defaults to `http://localhost:5173,http://127.0.0.1:5173`.

The dashboard's temporary exercise recommendations use a separate Python Gemini service. Follow [AIService/README.md](../AIService/README.md) to configure and run it. The Gemini API key stays in `AIService/.env`; recommendations are displayed in page state only and are not saved.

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
| `POST` | `/api/auth/login` | Sign in and receive a JWT |
| `GET` | `/api/auth/me` | Read the authenticated user |
| `POST` | `/api/activity/create` | Create an activity |
| `GET` | `/api/activity/mine` | Read the authenticated user's activities and recommendations |
| `GET` | `/api/activity/types` | Read the supported activity types |
| `POST` | `/api/activity/edit/{id}` | Update an activity |
| `DELETE` | `/api/activity/delete/{id}` | Delete an activity |
| `POST` | `/api/recommendation/generate` | Generate a recommendation |
| `GET` | `/api/recommendation/all` | Read the authenticated user's recommendations |

Except for registration and login, API endpoints require the JWT in an `Authorization: Bearer <token>` header. The Vite development server proxies `/api` requests to `http://localhost:8080`.
