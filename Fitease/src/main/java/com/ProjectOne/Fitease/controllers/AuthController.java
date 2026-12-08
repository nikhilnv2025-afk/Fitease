package com.ProjectOne.Fitease.controllers;

import com.ProjectOne.Fitease.models.UserResponseDTO;
import com.ProjectOne.Fitease.models.Users;
import com.ProjectOne.Fitease.models.UsersDTO;
import com.ProjectOne.Fitease.service.UserService;
import lombok.Data;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@Data
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public UserResponseDTO registerUser(@RequestBody UsersDTO usersDTO)
    {
        return userService.registerUser(usersDTO);
    }

    @GetMapping("/readall")
    public List<UserResponseDTO> readUsers(){
        return userService.readUsers();
    }

    @GetMapping("/readallusers")
    public List<Users> readAllUsers(){
        return userService.readAllUsers();
    }

}
