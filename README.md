# Fitease

Fitease is a full-stack fitness activity tracker. Users can create an account, log workouts, review their activity history, and request personalized exercise guidance from Gemini. AI-generated guidance is temporary until the user chooses to save it to their account.

The project is built as three cooperating services: a React web app, a Java REST API backed by PostgreSQL, and an optional Python AI service.

## What it does

- **Account access:** Register and sign in with email and password.
- **Activity tracking:** Add, review, and delete activities, including activity type, duration, and calories burned.
- **Personal dashboard:** View your profile and your own activity history with any saved recommendations.
- **AI exercise guidance:** Generate a structured recommendation with improvement ideas, practical suggestions, and safety reminders from activity details.
- **Explicit saving:** Review AI guidance in the dashboard and choose whether to save it with an activity.
- **Responsive interface:** Use the dashboard on desktop and mobile layouts.

## Architecture

```text
React + Vite browser app
  ├── /api/* ──> Spring Boot REST API ──> PostgreSQL
  │                └── JWT-authenticated account and activity operations
  └── /ai/*  ──> Vite development proxy ──> FastAPI service ──> Gemini API

The AI response stays in the page unless the user explicitly saves it through the Java API.
```

### Technology

| Area | Technologies |
|---|---|
| Frontend | React 19, Vite 8, JavaScript, CSS |
| Backend | Java 27, Spring Boot 4, Spring Data JPA, Maven |
| Database | PostgreSQL |
| Authentication | JWT bearer tokens, BCrypt password hashing |
| AI service | Python, FastAPI, Pydantic, Google Gemini API |

## Repository layout

```text
Fitease/
├── Frontend/   React application and Vite development proxy
├── Fitease/    Java REST API, persistence layer, and backend configuration
└── AIService/  FastAPI Gemini recommendation microservice
```

## Run locally

### Requirements

- Node.js and npm
- JDK 27
- PostgreSQL
- Python 3.10 or newer (only needed for AI recommendations)
- A Google AI Studio API key (only needed for AI recommendations)

### 1. Start PostgreSQL and configure the backend

Create a PostgreSQL database for the application. By default, the backend connects to `jdbc:postgresql://localhost:5433/Fitease`; set `DB_URL` if your local PostgreSQL uses a different port or database name.

Create `Fitease/.env` with your local settings:

```properties
DB_URL=jdbc:postgresql://localhost:5433/Fitease
DB_USERNAME=your_postgres_username
DB_PASSWORD=your_postgres_password
JWT_SECRET=your_base64_encoded_secret
```

`JWT_SECRET` must be Base64-encoded and decode to at least 32 bytes. You can generate one with OpenSSL:

```powershell
openssl rand -base64 32
```

The token lifetime defaults to one hour. `JWT_EXPIRATION_MS` can override it, and `CORS_ALLOWED_ORIGINS` can set a comma-separated frontend origin allowlist. The local Vite origins are allowed by default.

Start the API from the `Fitease/` directory:

```powershell
.\mvnw.cmd spring-boot:run
```

The API listens on `http://localhost:8080`.

### 2. Start the frontend

In a separate terminal:

```powershell
cd Frontend
npm ci
npm run dev
```

Open the local URL printed by Vite (normally `http://localhost:5173`). Vite proxies `/api` requests to the Java API.

### 3. (Optional) Enable Gemini recommendations

From the `AIService/` directory, create and activate a virtual environment, then install the Python dependencies:

```powershell
cd AIService
py -m venv .venv
.\.venv\Scripts\Activate.ps1
python -m pip install -r requirements.txt
Copy-Item .env.example .env
```

Edit `AIService/.env` and set:

```properties
GEMINI_API_KEY=your_google_ai_studio_key
AI_SERVICE_TOKEN=your_long_random_secret
GEMINI_MODEL=gemini-3.8-flash
```

For example, generate a random internal token with:

```powershell
py -c "import secrets; print(secrets.token_urlsafe(32))"
```

Run the AI service in its own terminal:

```powershell
uvicorn app:app --host 127.0.0.1 --port 8001
```

Restart the Vite server after changing the AI service `.env`; Vite reads the internal token when it starts. The browser does not receive the Gemini key or the internal token. AI features require this service and a working Gemini API key; account, activity, and saved-recommendation features work independently of it.

## API overview

The Java API routes are under `/api`. Except for registration and login, they require an `Authorization: Bearer <token>` header.

| Method | Endpoint | Purpose |
|---|---|---|
| `POST` | `/api/auth/register` | Create an account |
| `POST` | `/api/auth/login` | Sign in and receive a JWT |
| `GET` | `/api/auth/me` | Get the current account |
| `GET` | `/api/activity/types` | List supported activity types |
| `POST` | `/api/activity/create` | Add an activity |
| `GET` | `/api/activity/mine` | List the signed-in user's activities |
| `POST` | `/api/activity/edit/{id}` | Edit an activity |
| `DELETE` | `/api/activity/delete/{id}` | Delete an activity |
| `POST` | `/api/recommendation/generate` | Save a recommendation to an activity |
| `GET` | `/api/recommendation/all` | List the signed-in user's saved recommendations |

The Python service exposes `POST /generate-recommendation` and `GET /health`. During local development, the frontend calls it through `/ai/generate-recommendation`; the Vite proxy forwards requests to `http://127.0.0.1:8001` and adds the internal token server-side.

## Quality checks

Run these from their respective project directories:

```powershell
# Frontend
npm run lint
npm run build

# Java backend
.\mvnw.cmd test

# Python service
python -m py_compile app.py
```

## Security and scope

- Keep `Fitease/.env` and `AIService/.env` local; never commit database credentials, JWT secrets, Gemini keys, or the AI service token.
- Passwords are stored as BCrypt hashes. Protected Java API operations use expiring JWT bearer tokens.
- The AI service returns general fitness guidance, not medical advice. Its output depends on Gemini availability and quota.
- This repository documents local development. A public deployment URL is not included.

## More detail

- [Frontend documentation](Frontend/README.md)
- [Java API documentation](Fitease/README.md)
- [AI service setup](AIService/README.md)
