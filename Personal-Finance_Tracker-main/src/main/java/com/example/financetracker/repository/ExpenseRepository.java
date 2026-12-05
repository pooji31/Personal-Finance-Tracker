package com.example.financetracker.repository;

import com.example.financetracker.model.Expense;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Expense database operations.
 */
@Repository
public interface ExpenseRepository extends MongoRepository<Expense, String> {

    // Returns all expenses belonging ONLY to the given username
    List<Expense> findByUsername(String username);

    // Returns an expense by ID ONLY if owned by the given username
    Optional<Expense> findByIdAndUsername(String id, String username);
}
