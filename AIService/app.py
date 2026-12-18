import hmac
import logging
import os
from pathlib import Path

from dotenv import load_dotenv
from fastapi import FastAPI, Header, HTTPException
from google import genai
from google.genai import errors, types
from pydantic import BaseModel, ConfigDict, Field, ValidationError, field_validator

load_dotenv(Path(__file__).with_name(".env"))

app = FastAPI(title="Fitease AI Recommendation Service")
logger = logging.getLogger(__name__)


class ActivityInput(BaseModel):
    model_config = ConfigDict(extra="forbid")

    activityType: str = Field(min_length=1, max_length=80)
    duration: int = Field(gt=0, le=2147483647)
    caloriesBurned: int = Field(ge=0, le=2147483647)


class RecommendationOutput(BaseModel):
    recommendation: str
    improvements: list[str]
    suggestion: list[str]
    safety: list[str]

    @field_validator("recommendation")
    @classmethod
    def require_recommendation_text(cls, value: str) -> str:
        value = value.strip()
        if not value or len(value) > 1900:
            raise ValueError("Recommendation must be non-empty and concise.")
        return value

    @field_validator("improvements", "suggestion", "safety")
    @classmethod
    def require_nonempty_items(cls, values: list[str]) -> list[str]:
        values = [value.strip() for value in values]
        if (
            not values
            or len(values) > 5
            or any(not value or len(value) > 500 for value in values)
        ):
            raise ValueError("Recommendation lists must contain non-empty strings.")
        return values


def validate_recommendation(response: object) -> RecommendationOutput:
    validation_errors: list[ValidationError] = []
    try:
        parsed = getattr(response, "parsed", None)
    except ValidationError as error:
        validation_errors.append(error)
        parsed = None

    if parsed is not None:
        try:
            return RecommendationOutput.model_validate(parsed)
        except ValidationError as error:
            validation_errors.append(error)

    try:
        text = getattr(response, "text", None)
    except ValidationError as error:
        validation_errors.append(error)
        text = None
    if text:
        try:
            return RecommendationOutput.model_validate_json(text)
        except ValidationError as error:
            validation_errors.append(error)

    if validation_errors:
        invalid_fields = sorted({
            ".".join(str(part) for part in issue["loc"]) or "response"
            for error in validation_errors
            for issue in error.errors()
        })
        fields = ", ".join(invalid_fields)
        logger.warning("Gemini response validation failed for fields: %s", fields)
        raise HTTPException(
            status_code=502,
            detail=f"Gemini returned an incomplete or invalid recommendation. Check fields: {fields}.",
        )

    raise HTTPException(status_code=502, detail="Gemini returned an empty response.")


@app.get("/health")
def health() -> dict[str, str]:
    return {"status": "ok"}


@app.post("/generate-recommendation", response_model=RecommendationOutput)
def generate_recommendation(
    activity: ActivityInput,
    x_internal_token: str | None = Header(default=None),
) -> RecommendationOutput:
    expected_token = os.getenv("AI_SERVICE_TOKEN", "")
    if not expected_token:
        raise HTTPException(status_code=503, detail="AI service authentication is not configured.")
    if x_internal_token is None or not hmac.compare_digest(x_internal_token, expected_token):
        raise HTTPException(status_code=401, detail="Unauthorized.")

    api_key = os.getenv("GEMINI_API_KEY", "")
    if not api_key:
        raise HTTPException(status_code=503, detail="Gemini is not configured.")

    prompt = f"""Give conservative, general exercise guidance for this activity:
Exercise: {activity.activityType}
Duration: {activity.duration} minutes
Calories burned: {activity.caloriesBurned} kcal

Return a concise overall recommendation, 2 or 3 gradual improvement ideas, 2 or 3 practical
suggestions, and 1 or 2 safety reminders. Use only the activity facts above. Do not infer age,
sex, medical history, or fitness level. Do not diagnose or prescribe treatment. Do not claim
calorie estimates are exact. Include stopping if pain, dizziness, or unusual shortness of breath
occurs."""

    try:
        with genai.Client(api_key=api_key) as client:
            response = client.models.generate_content(
                model=os.getenv("GEMINI_MODEL", "gemini-3.8-flash"),
                contents=prompt,
                config=types.GenerateContentConfig(
                    response_mime_type="application/json",
                    response_schema=RecommendationOutput,
                    max_output_tokens=700,
                ),
            )
    except errors.APIError as error:
        logger.error("Gemini request failed (HTTP %s, status %s)", error.code, error.status)
        if error.code in (401, 403):
            detail = "Gemini rejected the API key or the key does not have API access."
        elif error.code == 404:
            detail = "The configured Gemini model was not found or is unavailable to this API key."
        elif error.code == 429:
            detail = "The Gemini API quota or rate limit was reached."
        elif error.code == 400:
            detail = "Gemini rejected the request. Check the model and structured-output support."
        else:
            detail = "Gemini could not complete the request. Check the Python service terminal."
        raise HTTPException(status_code=502, detail=detail) from error

    try:
        return validate_recommendation(response)
    except (TypeError, ValueError) as error:
        logger.warning("Gemini response could not be parsed (%s)", type(error).__name__)
        raise HTTPException(
            status_code=502,
            detail="Gemini returned an invalid recommendation. Try again or check the configured model.",
        ) from error
