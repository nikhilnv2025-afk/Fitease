package com.ProjectOne.Fitease.models;

import java.time.LocalDateTime;

public record UserResponseDTO(String firstName, String lastName, LocalDateTime createdAt, LocalDateTime updatedAt) {
}
