package com.ProjectOne.Fitease.service;

import com.ProjectOne.Fitease.mappers.UserMapper;
import com.ProjectOne.Fitease.models.UserResponseDTO;
import com.ProjectOne.Fitease.models.Users;
import com.ProjectOne.Fitease.models.UsersDTO;
import com.ProjectOne.Fitease.repositories.UsersRepo;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final UsersRepo usersRepo;

    public UserResponseDTO registerUser(UsersDTO usersDTO){
        var users = userMapper.toUsers(usersDTO);
        var savedUsers = usersRepo.save(users);
        return userMapper.toUserResponseDTO(savedUsers);

    }

    public List<UserResponseDTO> readUsers(){
        return usersRepo.findAll().stream().map(userMapper::toUserResponseDTO).collect(Collectors.toList());
    }

    public List<Users> readAllUsers(){
        return usersRepo.findAll();
    }


}
