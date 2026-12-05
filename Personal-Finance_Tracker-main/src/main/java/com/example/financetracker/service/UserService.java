package com.example.financetracker.service;

import com.example.financetracker.dto.RegisterRequest;
import com.example.financetracker.dto.RegisterResponse;
import com.example.financetracker.exception.DuplicateResourceException;
import com.example.financetracker.model.User;
import com.example.financetracker.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Service class handling user-related business logic.
 * 
 * @Service marks this class as a Spring-managed service component.
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Constructor injection (recommended Spring best practice)
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Registers a new user after validating uniqueness and hashing the password.
     */
    public RegisterResponse registerUser(RegisterRequest request) {
        // 1. Check if username is already taken
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("Username '" + request.getUsername() + "' is already taken");
        }

        // 2. Check if email is already registered
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email '" + request.getEmail() + "' is already registered");
        }

        // 3. Hash the plain text password using BCrypt
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        // 4. Create and populate the User document
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(encodedPassword); // NEVER store plain text password!

        // 5. Save the User document to MongoDB
        userRepository.save(user);

        // 6. Return response object (excluding password)
        return new RegisterResponse("User registered successfully", user.getUsername());
    }
}
