package com.example.projectspringwebflux.reactivecrud.domain.port.out;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Port (Interface) for User repository operations.
 * Defines the contract for user persistence without implementation details.
 * Uses reactive types (Mono, Flux) for non-blocking operations.
 */
public interface UserRepositoryPort {

    /**
     * Save a new user or update existing one
     * @param user User to save
     * @return Mono with saved user
     */
    Mono<User> save(User user);

    /**
     * Find user by unique identifier
     * @param id User identifier
     * @return Mono with user or empty if not found
     */
    Mono<User> findById(String id);

    /**
     * Find user by username
     * @param username Username to search
     * @return Mono with user or empty if not found
     */
    Mono<User> findByUsername(String username);

    /**
     * Find user by email
     * @param email Email to search
     * @return Mono with user or empty if not found
     */
    Mono<User> findByEmail(String email);

    /**
     * Find all users
     * @return Flux with all users
     */
    Flux<User> findAll();

    /**
     * Find all active users
     * @return Flux with active users
     */
    Flux<User> findAllActive();

    /**
     * Find users by role
     * @param roleId Role identifier
     * @return Flux with users having the specified role
     */
    Flux<User> findByRoleId(String roleId);

    /**
     * Delete user by identifier
     * @param id User identifier
     * @return Mono signaling completion
     */
    Mono<Void> deleteById(String id);

    /**
     * Check if username exists
     * @param username Username to check
     * @return Mono with true if exists, false otherwise
     */
    Mono<Boolean> existsByUsername(String username);

    /**
     * Check if email exists
     * @param email Email to check
     * @return Mono with true if exists, false otherwise
     */
    Mono<Boolean> existsByEmail(String email);

    /**
     * Count total users
     * @return Mono with user count
     */
    Mono<Long> count();
}
