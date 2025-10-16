package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.repository;

import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity.UserEntity;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Reactive MongoDB Repository for User entity.
 * Extends ReactiveMongoRepository for non-blocking database operations.
 */
@Repository
public interface UserMongoRepository extends ReactiveMongoRepository<UserEntity, String> {

    /**
     * Find user by username
     */
    Mono<UserEntity> findByUsername(String username);

    /**
     * Find user by email
     */
    Mono<UserEntity> findByEmail(String email);

    /**
     * Find all active users
     */
    Flux<UserEntity> findByActiveTrue();

    /**
     * Find users by role ID
     */
    @Query("{ 'roleIds': ?0 }")
    Flux<UserEntity> findByRoleIdsContaining(String roleId);

    /**
     * Check if username exists
     */
    Mono<Boolean> existsByUsername(String username);

    /**
     * Check if email exists
     */
    Mono<Boolean> existsByEmail(String email);
}
