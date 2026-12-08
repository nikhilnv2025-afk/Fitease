package com.ProjectOne.Fitease.models;

import java.time.LocalDateTime;
import java.util.List;

public record UsersDTO(String firstName, String lastName, String email, LocalDateTime createdAt, LocalDateTime updatedAt, String password) {
}
