package com.example.financetracker.dto;

/**
 * Data Transfer Object (DTO) for user registration responses.
 * Never includes sensitive information like plain or encoded passwords!
 */
public class RegisterResponse {

    private String message;
    private String username;

    public RegisterResponse() {
    }

    public RegisterResponse(String message, String username) {
        this.message = message;
        this.username = username;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
