package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.repository;

import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity.PermissionEntity;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Reactive MongoDB Repository for Permission entity.
 * Extends ReactiveMongoRepository for non-blocking database operations.
 */
@Repository
public interface PermissionMongoRepository extends ReactiveMongoRepository<PermissionEntity, String> {

    /**
     * Find permission by code
     */
    Mono<PermissionEntity> findByCode(String code);

    /**
     * Find permissions by IDs
     */
    Flux<PermissionEntity> findByIdIn(Set<String> ids);

    /**
     * Find all active permissions
     */
    Flux<PermissionEntity> findByActiveTrue();

    /**
     * Find permissions by resource
     */
    Flux<PermissionEntity> findByResource(String resource);

    /**
     * Find permissions by resource and action
     */
    Flux<PermissionEntity> findByResourceAndAction(String resource, String action);

    /**
     * Check if permission code exists
     */
    Mono<Boolean> existsByCode(String code);
}
