package com.example.financetracker.repository;

import com.example.financetracker.model.Income;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Income database operations.
 */
@Repository
public interface IncomeRepository extends MongoRepository<Income, String> {

    // Derived Query Methods enforcing user ownership filtering
    
    // Finds all income records belonging to a specific username
    List<Income> findByUsername(String username);

    // Finds a specific income record by ID ONLY if it belongs to the given username
    Optional<Income> findByIdAndUsername(String id, String username);
}
