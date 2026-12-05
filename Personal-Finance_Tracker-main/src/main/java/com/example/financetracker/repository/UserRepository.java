package com.example.financetracker.repository;

import com.example.financetracker.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for User document database operations.
 * Extends MongoRepository to get built-in CRUD operations like save(), findById(), deleteById().
 */
@Repository
public interface UserRepository extends MongoRepository<User, String> {

    // Derived Query Methods provided by Spring Data MongoDB
    
    // Finds a user by their unique username
    Optional<User> findByUsername(String username);

    // Checks if a user already exists with the given username
    boolean existsByUsername(String username);

    // Checks if a user already exists with the given email
    boolean existsByEmail(String email);
}
