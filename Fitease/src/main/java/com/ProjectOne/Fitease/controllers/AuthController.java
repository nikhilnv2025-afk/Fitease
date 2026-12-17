package com.ProjectOne.Fitease.controllers;

import com.ProjectOne.Fitease.config.JwtAuthenticationInterceptor;
import com.ProjectOne.Fitease.models.AuthUserDTO;
import com.ProjectOne.Fitease.models.LoginRequestDTO;
import com.ProjectOne.Fitease.models.LoginResponseDTO;
import com.ProjectOne.Fitease.models.UserResponseDTO;
import com.ProjectOne.Fitease.models.UsersDTO;
import com.ProjectOne.Fitease.service.JwtService;
import com.ProjectOne.Fitease.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final JwtService jwtService;

    @PostMapping("/register")
    public UserResponseDTO registerUser(@RequestBody UsersDTO usersDTO) {
        return userService.registerUser(usersDTO);
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO loginRequest) {
        if (loginRequest == null || loginRequest.email() == null || loginRequest.password() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email and password are required.");
        }
        AuthUserDTO user = userService.authenticateUser(loginRequest);
        return new LoginResponseDTO(jwtService.createToken(user.id()), user);
    }

    @GetMapping("/me")
    public AuthUserDTO getCurrentUser(HttpServletRequest request) {
        String userId = (String) request.getAttribute(JwtAuthenticationInterceptor.AUTHENTICATED_USER_ID);
        return userService.getAuthUser(userId);
    }
}
