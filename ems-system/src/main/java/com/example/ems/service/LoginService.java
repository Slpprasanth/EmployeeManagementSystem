package com.example.ems.service;

public class LoginService {

    private final AuthService authService = new AuthService();

    public boolean login(String username, String password) {
        boolean exists= authService.authenticate(username, password);
        if (!exists) {
            System.out.println("No user found. Please register first.");
            return false;
        }

        System.out.println("Login successful.");
        return true;
    }
}
