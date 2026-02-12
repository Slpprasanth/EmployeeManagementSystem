package com.example.ems.service;

import com.example.ems.repository.UserRepository;

public class AuthService {

    private UserRepository userRepository = new UserRepository();

    public boolean authenticate(String username, String password) {

        if (username == null || password == null ||
            username.isBlank() || password.isBlank()) {
            throw new IllegalArgumentException("Username or password cannot be empty");
        }

        return userRepository.existsByUsernameAndPassword(username, password);
    }
}

