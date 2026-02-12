package com.example.ems.service;

import com.example.ems.model.UserRegister;
import com.example.ems.repository.UserRepository;

public class RegisterService {

    private UserRepository userRepository = new UserRepository();

    public boolean register(String username, String password) {

        if (username == null || password == null ||
            username.isBlank() || password.isBlank()) {
            System.out.println("Username and password cannot be empty");
            return false;
        }
        if (!username.matches("[A-Za-z0-9]{4,15}"))
            throw new IllegalArgumentException("Username must be 4-15 characters (letters, numbers, underscore)");

        // Password validation
        if (password.length() < 6)
            throw new IllegalArgumentException("Password must be at least 6 characters");
        
        if (userRepository.existsByUsername(username)) {
            System.out.println("User already exists.");
            return false;
        }

        
        UserRegister user = new UserRegister(username, password);
        
        return userRepository.save(user);
            
    }
}

