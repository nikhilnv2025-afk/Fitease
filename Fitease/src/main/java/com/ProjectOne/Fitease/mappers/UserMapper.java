package com.ProjectOne.Fitease.mappers;

import com.ProjectOne.Fitease.models.UserResponseDTO;
import com.ProjectOne.Fitease.models.Users;
import com.ProjectOne.Fitease.models.UsersDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class UserMapper {

    public Users toUsers(UsersDTO usersDTO){
        var users = new Users();
        users.setFirstName(usersDTO.firstName());
        users.setEmail(usersDTO.email());
        users.setLastName(usersDTO.lastName());

        return users;
    }

    public UserResponseDTO toUserResponseDTO(Users users){
        return new UserResponseDTO(users.getFirstName(), users.getLastName(),users.getCreatedAt(),users.getUpdatedAt());

    }
}


