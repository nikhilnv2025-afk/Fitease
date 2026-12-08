package com.ProjectOne.Fitease.models;

import java.time.LocalDateTime;
import java.util.Map;

public record ActivityDTO(ActivityType activityType, Integer duration, Integer caloriesBurned, String user_id) {
}
