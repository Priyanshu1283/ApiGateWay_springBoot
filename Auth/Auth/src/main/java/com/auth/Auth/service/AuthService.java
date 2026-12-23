package com.auth.Auth.service;

import org.springframework.stereotype.Service;

import com.auth.Auth.dto.request.LoginRequest;
import com.auth.Auth.dto.request.LogoutRequest;
import com.auth.Auth.dto.request.RegisterRequest;
import com.auth.Auth.dto.response.AuthResponse;
import com.auth.Auth.entity.User;
import com.auth.Auth.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    // 1. REGISTER
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email is already registered!");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // Plain text for learning; later use BCrypt with Spring Security
        user.setLoggedIn(false);

        User savedUser = userRepository.save(user);

        return new AuthResponse(
                "User registered successfully",
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.isLoggedIn()
        );
    }

    // 2. LOGIN
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with email: " + request.getEmail()));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password!");
        }

        user.setLoggedIn(true);
        User updatedUser = userRepository.save(user);

        return new AuthResponse(
                "Login successful",
                updatedUser.getId(),
                updatedUser.getName(),
                updatedUser.getEmail(),
                updatedUser.isLoggedIn()
        );
    }

    // 3. LOGOUT
    public AuthResponse logout(LogoutRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with email: " + request.getEmail()));

        user.setLoggedIn(false);
        User updatedUser = userRepository.save(user);

        return new AuthResponse(
                "Logout successful",
                updatedUser.getId(),
                updatedUser.getName(),
                updatedUser.getEmail(),
                updatedUser.isLoggedIn()
        );
    }
}