package com.example.financetracker.controller;

import com.example.financetracker.dto.SummaryResponse;
import com.example.financetracker.service.SummaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller exposing the financial summary endpoint.
 */
@RestController
@RequestMapping("/api/summary")
public class SummaryController {

    private final SummaryService summaryService;

    public SummaryController(SummaryService summaryService) {
        this.summaryService = summaryService;
    }

    /**
     * GET /api/summary
     * Calculates total income, total expenses, and balance for the logged-in user.
     */
    @GetMapping
    public ResponseEntity<SummaryResponse> getSummary(Authentication authentication) {
        String username = authentication.getName();
        SummaryResponse summary = summaryService.getSummaryForUser(username);
        return ResponseEntity.ok(summary);
    }
}
