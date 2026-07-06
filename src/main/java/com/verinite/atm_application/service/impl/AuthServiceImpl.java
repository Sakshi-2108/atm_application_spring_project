package com.verinite.atm_application.service.impl;

import com.verinite.atm_application.dto.LoginRequest;
import com.verinite.atm_application.dto.LoginResponse;
import com.verinite.atm_application.dto.RegisterRequest;
import com.verinite.atm_application.entity.User;
import com.verinite.atm_application.repository.UserRepository;
import com.verinite.atm_application.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    @Override

    public String register(RegisterRequest request) {

        // Manual Validation
        if(!request.getEmail().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\\\.[A-Za-z]{2,6}$")){
            throw new RuntimeException("Incorrect E-mail Format & email required  ");
        }
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            throw new RuntimeException("Username is required");
        }

        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            throw new RuntimeException("Password is required");
        }

        /*if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new RuntimeException("Email is required");
        }*/

        if (request.getMobile() == null || request.getMobile().trim().isEmpty()) {
            throw new RuntimeException("Mobile is required");
        }

        if (request.getRole() == null || request.getRole().trim().isEmpty()) {
            throw new RuntimeException("Role is required");
        }

        // Duplicate Username Check
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        // Duplicate Email Check
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(request.getPassword()) // BCrypt later
                .email(request.getEmail())
                .mobile(request.getMobile())
                .role(request.getRole())
                .enabled(true)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        return "User Registered Successfully";
    }
    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid Username"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        return new LoginResponse("Login Successful");
    }

}