package com.bearbros.service;

import com.bearbros.dto.AuthResponse;
import com.bearbros.dto.LoginRequest;
import com.bearbros.dto.RegisterRequest;
import com.bearbros.model.User;
import com.bearbros.repository.UserRepository;
import com.bearbros.config.JwtUtil;
import com.bearbros.exception.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new AuthenticationException("Phone number already registered");
        }

        User user = new User();
        user.setName(request.getName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER");

        User savedUser = userRepository.save(user);
        String token = jwtUtil.generateToken(savedUser.getPhoneNumber(), savedUser.getRole());

        return new AuthResponse(token, savedUser.getRole(), savedUser.getName(), 
                              savedUser.getPhoneNumber(), "Registration successful");
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByPhoneNumber(request.getPhoneNumber())
                .orElseThrow(() -> new AuthenticationException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new AuthenticationException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getPhoneNumber(), user.getRole());

        return new AuthResponse(token, user.getRole(), user.getName(), 
                              user.getPhoneNumber(), "Login successful");
    }

    public Optional<User> findByPhoneNumber(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber);
    }
}