package com.example.financetracker.service;

import com.example.financetracker.dto.ExpenseRequest;
import com.example.financetracker.dto.ExpenseResponse;
import com.example.financetracker.exception.ResourceNotFoundException;
import com.example.financetracker.model.Expense;
import com.example.financetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class handling Expense business logic and enforcing user isolation.
 */
@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    /**
     * Creates a new Expense record bound to the authenticated username.
     */
    public ExpenseResponse addExpense(ExpenseRequest request, String username) {
        Expense expense = new Expense(
                request.getDescription(),
                request.getAmount(),
                request.getCategory(),
                request.getDate(),
                username // Explicitly bind record to authenticated user
        );

        Expense savedExpense = expenseRepository.save(expense);
        return mapToResponse(savedExpense);
    }

    /**
     * Retrieves all Expense records belonging ONLY to the authenticated username.
     */
    public List<ExpenseResponse> getAllExpensesForUser(String username) {
        return expenseRepository.findByUsername(username)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a specific Expense record by ID ONLY if it belongs to the authenticated username.
     */
    public ExpenseResponse getExpenseByIdForUser(String id, String username) {
        Expense expense = expenseRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new ResourceNotFoundException("Expense record not found with ID: " + id));

        return mapToResponse(expense);
    }

    /**
     * Updates an existing Expense record by ID ONLY if it belongs to the authenticated username.
     */
    public ExpenseResponse updateExpenseForUser(String id, ExpenseRequest request, String username) {
        Expense existingExpense = expenseRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new ResourceNotFoundException("Expense record not found with ID: " + id));

        existingExpense.setDescription(request.getDescription());
        existingExpense.setAmount(request.getAmount());
        existingExpense.setCategory(request.getCategory());
        existingExpense.setDate(request.getDate());

        Expense updatedExpense = expenseRepository.save(existingExpense);
        return mapToResponse(updatedExpense);
    }

    /**
     * Deletes a specific Expense record by ID ONLY if it belongs to the authenticated username.
     */
    public void deleteExpenseForUser(String id, String username) {
        Expense expense = expenseRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new ResourceNotFoundException("Expense record not found with ID: " + id));

        expenseRepository.delete(expense);
    }

    // Helper mapper method: Model -> DTO
    private ExpenseResponse mapToResponse(Expense expense) {
        return new ExpenseResponse(
                expense.getId(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getDate(),
                expense.getUsername()
        );
    }
}
