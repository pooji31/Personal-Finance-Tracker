package com.example.financetracker.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Model class representing a User document in MongoDB.
 * 
 * @Document specifies that instances of this class will be stored in the 'users' collection in MongoDB.
 */
@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String username;

    private String email;

    // Must ALWAYS store encoded BCrypt hash, never plain text!
    private String password;

    // Default constructor (required by MongoDB driver for deserialization)
    public User() {
    }

    // Parameterized constructor
    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
