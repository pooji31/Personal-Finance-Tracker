package com.example.financetracker.dto;

import java.time.LocalDate;

/**
 * Data Transfer Object for Income API responses.
 */
public class IncomeResponse {

    private String id;
    private String source;
    private Double amount;
    private LocalDate date;
    private String description;
    private String username;

    public IncomeResponse() {
    }

    public IncomeResponse(String id, String source, Double amount, LocalDate date, String description, String username) {
        this.id = id;
        this.source = source;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.username = username;
    }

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
