# Fitease AI Recommendation Service

This local Python microservice accepts an exercise type, duration, and calories burned, then asks Gemini for structured exercise guidance. The dashboard calls it through the Vite development-server proxy. The Gemini key and internal token stay in this service's `.env`. The service itself does not write to the database; a generated result stays on the page unless the user explicitly saves it through the Java API.

For the full application overview and end-to-end local setup, see the [project README](../README.md).

## Setup on Windows

Use Python 3.10 or newer. From this directory:

```powershell
py -m venv .venv
.\.venv\Scripts\Activate.ps1
python -m pip install -r requirements.txt
Copy-Item .env.example .env
```

Edit `.env` and set:

- `GEMINI_API_KEY` to a Google AI Studio API key.
- `AI_SERVICE_TOKEN` to a long random secret. The Vite proxy reads this file and adds the token to its server-side request to Python.
- `GEMINI_MODEL` optionally; it defaults to `gemini-3.8-flash`.

Run the service:

```powershell
uvicorn app:app --host 127.0.0.1 --port 8001
```

Keep the terminal running. In another terminal, start the frontend with `npm run dev`. Restart Vite after changing `.env`, since it reads the proxy settings on startup. The browser never receives the Gemini key or the internal token.
