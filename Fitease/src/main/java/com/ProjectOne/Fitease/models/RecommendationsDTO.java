package com.ProjectOne.Fitease.models;

import java.time.LocalDateTime;
import java.util.List;

public record RecommendationsDTO(String type, String recommendation, List<String> improvements, List<String> suggestion, List<String> safety, LocalDateTime createdAt, LocalDateTime updatedAt,String activity_id, String userid) {
}
