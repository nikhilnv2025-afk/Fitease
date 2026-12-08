package com.ProjectOne.Fitease.mappers;

import com.ProjectOne.Fitease.models.UserResponseDTO;
import com.ProjectOne.Fitease.models.Users;
import com.ProjectOne.Fitease.models.UsersDTO;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;

@Service
public class UserMapper {

    public Users toUsers(UsersDTO usersDTO){
        var users = new Users();
        users.setFirstName(usersDTO.firstName());
        users.setEmail(usersDTO.email());
        users.setLastName(usersDTO.lastName());
        users.setPassword(usersDTO.password());
        users.setCreatedAt(Instant.parse("2026-12-07T23:03:00.393Z").atZone(ZoneOffset.UTC).toLocalDateTime());
        users.setUpdatedAt(Instant.parse("2026-12-07T23:03:00.393Z").atZone(ZoneOffset.UTC).toLocalDateTime());


        return users;
    }

    public UserResponseDTO toUserResponseDTO(Users users){
        return new UserResponseDTO(users.getFirstName(), users.getLastName(),users.getCreatedAt(),users.getUpdatedAt());

    }
}


