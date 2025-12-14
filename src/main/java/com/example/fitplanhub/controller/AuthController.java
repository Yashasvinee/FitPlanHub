package com.example.fitplanhub.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.fitplanhub.model.User;
import com.example.fitplanhub.repository.UserRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // ===== SIGNUP =====
    @PostMapping("/signup")
    public String signup(@RequestBody User user) {
        // Check if email exists
        Optional<User> existing = userRepository.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            return "Email already exists";
        }

        // Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "Signup successful";
    }

    // ===== LOGIN =====
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        Optional<User> existing = userRepository.findByEmail(user.getEmail());
        if (existing.isPresent()) {
            User u = existing.get();
            if (passwordEncoder.matches(user.getPassword(), u.getPassword())) {
                return "Login successful as " + u.getRole() + " (ID: " + u.getId() + ")";
            }
            return "Invalid password";
        }
        return "User not found";
    }
}
