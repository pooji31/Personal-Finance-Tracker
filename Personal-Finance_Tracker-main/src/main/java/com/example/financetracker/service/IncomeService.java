package com.example.financetracker.service;

import com.example.financetracker.dto.IncomeRequest;
import com.example.financetracker.dto.IncomeResponse;
import com.example.financetracker.exception.ResourceNotFoundException;
import com.example.financetracker.model.Income;
import com.example.financetracker.repository.IncomeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class handling Income business logic and enforcing user isolation.
 */
@Service
public class IncomeService {

    private final IncomeRepository incomeRepository;

    public IncomeService(IncomeRepository incomeRepository) {
        this.incomeRepository = incomeRepository;
    }

    /**
     * Creates a new Income record bound to the authenticated username.
     */
    public IncomeResponse addIncome(IncomeRequest request, String username) {
        Income income = new Income(
                request.getSource(),
                request.getAmount(),
                request.getDate(),
                request.getDescription(),
                username // Explicitly bind record to authenticated user
        );

        Income savedIncome = incomeRepository.save(income);
        return mapToResponse(savedIncome);
    }

    /**
     * Retrieves all Income records belonging ONLY to the authenticated username.
     */
    public List<IncomeResponse> getAllIncomesForUser(String username) {
        return incomeRepository.findByUsername(username)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a specific Income record by ID ONLY if it belongs to the authenticated username.
     */
    public IncomeResponse getIncomeByIdForUser(String id, String username) {
        Income income = incomeRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new ResourceNotFoundException("Income record not found with ID: " + id));

        return mapToResponse(income);
    }

    /**
     * Updates an existing Income record by ID ONLY if it belongs to the authenticated username.
     */
    public IncomeResponse updateIncomeForUser(String id, IncomeRequest request, String username) {
        Income existingIncome = incomeRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new ResourceNotFoundException("Income record not found with ID: " + id));

        existingIncome.setSource(request.getSource());
        existingIncome.setAmount(request.getAmount());
        existingIncome.setDate(request.getDate());
        existingIncome.setDescription(request.getDescription());

        Income updatedIncome = incomeRepository.save(existingIncome);
        return mapToResponse(updatedIncome);
    }

    /**
     * Deletes a specific Income record by ID ONLY if it belongs to the authenticated username.
     */
    public void deleteIncomeForUser(String id, String username) {
        Income income = incomeRepository.findByIdAndUsername(id, username)
                .orElseThrow(() -> new ResourceNotFoundException("Income record not found with ID: " + id));

        incomeRepository.delete(income);
    }

    // Helper mapper method: Model -> DTO
    private IncomeResponse mapToResponse(Income income) {
        return new IncomeResponse(
                income.getId(),
                income.getSource(),
                income.getAmount(),
                income.getDate(),
                income.getDescription(),
                income.getUsername()
        );
    }
}
