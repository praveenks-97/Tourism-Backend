package com.tourism.smarttourism.service;

import com.tourism.smarttourism.entity.User;
import com.tourism.smarttourism.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repository;

    public AuthService(UserRepository repository) {
        this.repository = repository;
    }
    public String register(User user) {

        if (repository.findByEmail(user.getEmail()).isPresent()) {
            return "Email already exists!";
        }

        repository.save(user);
        return "User Registered Successfully";
    }

    // LOGIN
    public String login(String email, String password) {

        User user = repository.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return "User not found";
        }

        if (!user.getPassword().equals(password)) {
            return "Invalid password";
        }

        return "Login Successful";
    }
}