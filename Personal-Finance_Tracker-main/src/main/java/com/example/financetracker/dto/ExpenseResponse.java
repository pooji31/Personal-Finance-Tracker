package com.example.financetracker.dto;

import java.time.LocalDate;

/**
 * Data Transfer Object for Expense API responses.
 */
public class ExpenseResponse {

    private String id;
    private String description;
    private Double amount;
    private String category;
    private LocalDate date;
    private String username;

    public ExpenseResponse() {
    }

    public ExpenseResponse(String id, String description, Double amount, String category, LocalDate date, String username) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.username = username;
    }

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
