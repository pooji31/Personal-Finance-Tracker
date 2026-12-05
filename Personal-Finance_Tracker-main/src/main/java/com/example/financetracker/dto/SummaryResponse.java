package com.example.financetracker.dto;

/**
 * Data Transfer Object representing the user's financial summary dashboard metrics.
 */
public class SummaryResponse {

    private Double totalIncome;
    private Double totalExpenses;
    private Double balance;

    public SummaryResponse() {
    }

    public SummaryResponse(Double totalIncome, Double totalExpenses, Double balance) {
        this.totalIncome = totalIncome;
        this.totalExpenses = totalExpenses;
        this.balance = balance;
    }

    public Double getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(Double totalIncome) {
        this.totalIncome = totalIncome;
    }

    public Double getTotalExpenses() {
        return totalExpenses;
    }

    public void setTotalExpenses(Double totalExpenses) {
        this.totalExpenses = totalExpenses;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
