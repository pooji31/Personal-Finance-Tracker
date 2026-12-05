package com.example.financetracker.controller;

import com.example.financetracker.dto.RegisterRequest;
import com.example.financetracker.dto.RegisterResponse;
import com.example.financetracker.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller exposing authentication endpoints (e.g., user registration).
 * 
 * @RestController combines @Controller and @ResponseBody, automatically serializing return values to JSON.
 * @RequestMapping maps HTTP requests to /api/auth path.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Endpoint to register a new user.
     * 
     * @Valid triggers automatic validation on the RegisterRequest body based on annotations (@NotBlank, etc.).
     * @RequestBody binds the incoming HTTP JSON payload to the RegisterRequest Java object.
     */
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> registerUser(@Valid @RequestBody RegisterRequest request) {
        RegisterResponse response = userService.registerUser(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
