package com.Resume_Project.My_Cricket_Application.controller;

import com.Resume_Project.My_Cricket_Application.config.JwtUtil;
import com.Resume_Project.My_Cricket_Application.model.User;
import com.Resume_Project.My_Cricket_Application.repository.UserRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    // 🔐 Password encoder (VERY IMPORTANT)
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // Constructor Injection
    public AuthController(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }

    // ===============================
    // 🔹 SIGNUP (REGISTER USER)
    // ===============================
    @PostMapping("/signup")
    public String signup(@RequestBody User user) {

        // 🔐 Encrypt password before saving
        user.setPassword(encoder.encode(user.getPassword()));

        userRepository.save(user);

        return "✅ User registered successfully!";
    }

    // ===============================
    // 🔹 LOGIN (GENERATE JWT TOKEN)
    // ===============================
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        Optional<User> existingUser =
                userRepository.findByUsername(user.getUsername());

        if (existingUser.isPresent()) {

            // 🔐 Compare encrypted password
            if (encoder.matches(user.getPassword(),
                    existingUser.get().getPassword())) {

                // 🔥 Generate JWT token
                return jwtUtil.generateToken(user.getUsername());
            }
        }

        return "❌ Invalid username or password";
    }
}