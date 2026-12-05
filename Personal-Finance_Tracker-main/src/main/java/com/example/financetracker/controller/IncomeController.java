package com.example.financetracker.controller;

import com.example.financetracker.dto.IncomeRequest;
import com.example.financetracker.dto.IncomeResponse;
import com.example.financetracker.service.IncomeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller exposing Income endpoints.
 * All endpoints require authentication.
 */
@RestController
@RequestMapping("/api/income")
public class IncomeController {

    private final IncomeService incomeService;

    public IncomeController(IncomeService incomeService) {
        this.incomeService = incomeService;
    }

    /**
     * POST /api/income
     * Creates a new Income entry for the authenticated user.
     */
    @PostMapping
    public ResponseEntity<IncomeResponse> createIncome(
            @Valid @RequestBody IncomeRequest request,
            Authentication authentication) {
        String username = authentication.getName(); // Extract currently logged-in username
        IncomeResponse response = incomeService.addIncome(request, username);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * GET /api/income
     * Retrieves all Income entries for the authenticated user.
     */
    @GetMapping
    public ResponseEntity<List<IncomeResponse>> getUserIncomes(Authentication authentication) {
        String username = authentication.getName();
        List<IncomeResponse> responseList = incomeService.getAllIncomesForUser(username);
        return ResponseEntity.ok(responseList);
    }

    /**
     * GET /api/income/{id}
     * Retrieves a specific Income entry by ID if owned by the authenticated user.
     */
    @GetMapping("/{id}")
    public ResponseEntity<IncomeResponse> getIncomeById(
            @PathVariable String id,
            Authentication authentication) {
        String username = authentication.getName();
        IncomeResponse response = incomeService.getIncomeByIdForUser(id, username);
        return ResponseEntity.ok(response);
    }

    /**
     * PUT /api/income/{id}
     * Updates an existing Income entry by ID if owned by the authenticated user.
     */
    @PutMapping("/{id}")
    public ResponseEntity<IncomeResponse> updateIncome(
            @PathVariable String id,
            @Valid @RequestBody IncomeRequest request,
            Authentication authentication) {
        String username = authentication.getName();
        IncomeResponse response = incomeService.updateIncomeForUser(id, request, username);
        return ResponseEntity.ok(response);
    }

    /**
     * DELETE /api/income/{id}
     * Deletes a specific Income entry by ID if owned by the authenticated user.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIncome(
            @PathVariable String id,
            Authentication authentication) {
        String username = authentication.getName();
        incomeService.deleteIncomeForUser(id, username);
        return ResponseEntity.ok("Income record deleted successfully");
    }
}
