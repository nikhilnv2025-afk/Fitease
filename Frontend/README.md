# Fitease frontend

The React and Vite application for Fitease includes account registration and login, the activity dashboard, and responsive activity and recommendation views.

For the full-stack architecture, local setup, API details, and validation commands, see the [project README](../README.md).

## Run the frontend

From this directory:

```powershell
npm ci
npm run dev
```

The Vite development server proxies `/api` to the Java API on port `8080` and `/ai` to the Python service on port `8001`. See the [project setup guide](../README.md#run-locally) to configure and run those services.
