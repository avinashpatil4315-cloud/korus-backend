package com.korus.ems.controller;

import com.korus.ems.user.User;
import com.korus.ems.repository.UserRepository;
import com.korus.ems.response.ApiResponse;
import com.korus.ems.dto.LoginDTO;
import com.korus.ems.security.JwtUtil;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;   // 🔥 Inject JwtUtil

    // ✅ REGISTER ADMIN (First Time Only)
    @PostMapping("/register")
    public ApiResponse<String> register(@RequestBody User user) {

        // 🔍 Check if username already exists
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        // 🔐 Encrypt password using BCrypt
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // 👑 Default role = ADMIN
        user.setRole("ADMIN");

        userRepository.save(user);

        return new ApiResponse<>(
                true,
                "Admin registered successfully",
                null
        );
    }

    // ✅ LOGIN (Now returns JWT)
    @PostMapping("/login")
    public ApiResponse<String> login(@Valid @RequestBody LoginDTO loginDTO) {

        // 🔍 Find user by username
        User user = userRepository.findByUsername(loginDTO.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        // 🔐 Compare raw password with encrypted password
        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid username or password");
        }

        // 🔐 Generate JWT Token
        String token = jwtUtil.generateToken(user.getUsername());

        return new ApiResponse<>(
                true,
                "Login successful",
                token
        );
    }
}