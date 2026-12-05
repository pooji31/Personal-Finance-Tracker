package com.example.financetracker.service;

import com.example.financetracker.dto.SummaryResponse;
import com.example.financetracker.model.Expense;
import com.example.financetracker.model.Income;
import com.example.financetracker.repository.ExpenseRepository;
import com.example.financetracker.repository.IncomeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class responsible for aggregating financial metrics (Total Income, Total Expenses, Balance).
 */
@Service
public class SummaryService {

    private final IncomeRepository incomeRepository;
    private final ExpenseRepository expenseRepository;

    public SummaryService(IncomeRepository incomeRepository, ExpenseRepository expenseRepository) {
        this.incomeRepository = incomeRepository;
        this.expenseRepository = expenseRepository;
    }

    /**
     * Calculates total income, total expenses, and net balance for the authenticated user.
     * 
     * Formula: Balance = Total Income - Total Expenses
     */
    public SummaryResponse getSummaryForUser(String username) {
        // 1. Fetch user's incomes and sum amounts
        List<Income> incomes = incomeRepository.findByUsername(username);
        double totalIncome = incomes.stream()
                .mapToDouble(Income::getAmount)
                .sum();

        // 2. Fetch user's expenses and sum amounts
        List<Expense> expenses = expenseRepository.findByUsername(username);
        double totalExpenses = expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        // 3. Calculate net remaining balance
        double balance = totalIncome - totalExpenses;

        return new SummaryResponse(totalIncome, totalExpenses, balance);
    }
}
