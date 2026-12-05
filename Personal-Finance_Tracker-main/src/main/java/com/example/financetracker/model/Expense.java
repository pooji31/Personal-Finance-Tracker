package com.example.financetracker.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

/**
 * Model class representing an Expense document in MongoDB.
 * Stored in the 'expenses' collection.
 */
@Document(collection = "expenses")
public class Expense {

    @Id
    private String id;

    private String description; // e.g., Groceries
    private Double amount;      // e.g., 2500.0
    private String category;    // e.g., Food, Transport, Bills, Shopping, Entertainment, Health, Education, Other
    private LocalDate date;     // e.g., 2026-07-20
    private String username;    // Owner username to enforce multi-user data security

    public Expense() {
    }

    public Expense(String description, Double amount, String category, LocalDate date, String username) {
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.username = username;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
