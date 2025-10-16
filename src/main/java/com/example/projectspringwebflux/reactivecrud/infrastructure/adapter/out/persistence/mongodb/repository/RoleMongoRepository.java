package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.repository;

import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity.RoleEntity;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Reactive MongoDB Repository for Role entity.
 * Extends ReactiveMongoRepository for non-blocking database operations.
 */
@Repository
public interface RoleMongoRepository extends ReactiveMongoRepository<RoleEntity, String> {

    /**
     * Find role by name
     */
    Mono<RoleEntity> findByName(String name);

    /**
     * Find roles by IDs
     */
    Flux<RoleEntity> findByIdIn(Set<String> ids);

    /**
     * Find all active roles
     */
    Flux<RoleEntity> findByActiveTrue();

    /**
     * Find roles by permission ID
     */
    @Query("{ 'permissionIds': ?0 }")
    Flux<RoleEntity> findByPermissionIdsContaining(String permissionId);

    /**
     * Check if role name exists
     */
    Mono<Boolean> existsByName(String name);
}
