package com.ProjectOne.Fitease.models;

import java.util.List;

public record RecommendationResponseDTO(String recommendation, List<String> safety, List<String> suggestion, List<String> improvements) {
}
