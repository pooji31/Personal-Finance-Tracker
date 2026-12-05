package com.example.financetracker.controller;

import com.example.financetracker.dto.ExpenseRequest;
import com.example.financetracker.dto.ExpenseResponse;
import com.example.financetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller exposing Expense endpoints.
 * All endpoints require authentication.
 */
@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    /**
     * POST /api/expenses
     * Creates a new Expense entry for the authenticated user.
     */
    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(
            @Valid @RequestBody ExpenseRequest request,
            Authentication authentication) {
        String username = authentication.getName();
        ExpenseResponse response = expenseService.addExpense(request, username);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * GET /api/expenses
     * Retrieves all Expense entries for the authenticated user.
     */
    @GetMapping
    public ResponseEntity<List<ExpenseResponse>> getUserExpenses(Authentication authentication) {
        String username = authentication.getName();
        List<ExpenseResponse> responseList = expenseService.getAllExpensesForUser(username);
        return ResponseEntity.ok(responseList);
    }

    /**
     * GET /api/expenses/{id}
     * Retrieves a specific Expense entry by ID if owned by the authenticated user.
     */
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpenseById(
            @PathVariable String id,
            Authentication authentication) {
        String username = authentication.getName();
        ExpenseResponse response = expenseService.getExpenseByIdForUser(id, username);
        return ResponseEntity.ok(response);
    }

    /**
     * PUT /api/expenses/{id}
     * Updates an existing Expense entry by ID if owned by the authenticated user.
     */
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(
            @PathVariable String id,
            @Valid @RequestBody ExpenseRequest request,
            Authentication authentication) {
        String username = authentication.getName();
        ExpenseResponse response = expenseService.updateExpenseForUser(id, request, username);
        return ResponseEntity.ok(response);
    }

    /**
     * DELETE /api/expenses/{id}
     * Deletes a specific Expense entry by ID if owned by the authenticated user.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteExpense(
            @PathVariable String id,
            Authentication authentication) {
        String username = authentication.getName();
        expenseService.deleteExpenseForUser(id, username);
        return ResponseEntity.ok("Expense record deleted successfully");
    }
}
