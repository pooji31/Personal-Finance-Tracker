package com.example.financetracker.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

/**
 * Model class representing an Income document in MongoDB.
 * Stored in the 'incomes' collection.
 */
@Document(collection = "incomes")
public class Income {

    @Id
    private String id;

    private String source;      // e.g., Salary, Freelancing, Scholarship
    private Double amount;      // e.g., 50000.0
    private LocalDate date;     // e.g., 2026-07-01
    private String description; // e.g., Monthly salary
    private String username;    // Owner username to enforce multi-user data security

    public Income() {
    }

    public Income(String source, Double amount, LocalDate date, String description, String username) {
        this.source = source;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.username = username;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
