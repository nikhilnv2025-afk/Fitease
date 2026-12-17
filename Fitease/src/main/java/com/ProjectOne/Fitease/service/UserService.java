package com.ProjectOne.Fitease.service;

import com.ProjectOne.Fitease.mappers.UserMapper;
import com.ProjectOne.Fitease.models.AuthUserDTO;
import com.ProjectOne.Fitease.models.LoginRequestDTO;
import com.ProjectOne.Fitease.models.UserResponseDTO;
import com.ProjectOne.Fitease.models.Users;
import com.ProjectOne.Fitease.models.UsersDTO;
import com.ProjectOne.Fitease.repositories.UsersRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final UsersRepo usersRepo;
    private final PasswordEncoder passwordEncoder;

    public UserResponseDTO registerUser(UsersDTO usersDTO){
        if (usersDTO.firstName() == null || usersDTO.firstName().isBlank()
                || usersDTO.lastName() == null || usersDTO.lastName().isBlank()
                || usersDTO.email() == null || usersDTO.email().isBlank()
                || usersDTO.password() == null || usersDTO.password().length() < 8) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "First name, last name, email, and a password of at least 8 characters are required.");
        }
        if (usersRepo.findByEmail(usersDTO.email()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this email already exists.");
        }
        var users = userMapper.toUsers(usersDTO);
        users.setPassword(passwordEncoder.encode(usersDTO.password()));
        var savedUsers = usersRepo.save(users);
        return userMapper.toUserResponseDTO(savedUsers);

    }

    public AuthUserDTO authenticateUser(LoginRequestDTO loginRequest) {
        var user = usersRepo.findByEmail(loginRequest.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password."));
        if (!passwordEncoder.matches(loginRequest.password(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password.");
        }
        return toAuthUserDTO(user);
    }

    public AuthUserDTO getAuthUser(String userId) {
        var user = usersRepo.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "The authenticated user no longer exists."));
        return toAuthUserDTO(user);
    }

    private AuthUserDTO toAuthUserDTO(Users user) {
        return new AuthUserDTO(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail());
    }

}
