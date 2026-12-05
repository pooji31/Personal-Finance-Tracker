package com.example.financetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

/**
 * Data Transfer Object for creating an Income record.
 */
public class IncomeRequest {

    @NotBlank(message = "Source cannot be empty")
    private String source;

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    @NotNull(message = "Date cannot be null")
    private LocalDate date;

    @NotBlank(message = "Description cannot be empty")
    private String description;

    public IncomeRequest() {
    }

    public IncomeRequest(String source, Double amount, LocalDate date, String description) {
        this.source = source;
        this.amount = amount;
        this.date = date;
        this.description = description;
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
}
