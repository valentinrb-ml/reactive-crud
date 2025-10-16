package com.example.projectspringwebflux.reactivecrud.domain.port.out;

import com.example.projectspringwebflux.reactivecrud.domain.model.Permission;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Port (Interface) for Permission repository operations.
 * Defines the contract for permission persistence without implementation details.
 * Uses reactive types (Mono, Flux) for non-blocking operations.
 */
public interface PermissionRepositoryPort {

    /**
     * Save a new permission or update existing one
     * @param permission Permission to save
     * @return Mono with saved permission
     */
    Mono<Permission> save(Permission permission);

    /**
     * Find permission by unique identifier
     * @param id Permission identifier
     * @return Mono with permission or empty if not found
     */
    Mono<Permission> findById(String id);

    /**
     * Find permission by code
     * @param code Permission code
     * @return Mono with permission or empty if not found
     */
    Mono<Permission> findByCode(String code);

    /**
     * Find permissions by identifiers
     * @param ids Set of permission identifiers
     * @return Flux with permissions
     */
    Flux<Permission> findByIdIn(Set<String> ids);

    /**
     * Find all permissions
     * @return Flux with all permissions
     */
    Flux<Permission> findAll();

    /**
     * Find all active permissions
     * @return Flux with active permissions
     */
    Flux<Permission> findAllActive();

    /**
     * Find permissions by resource
     * @param resource Resource name
     * @return Flux with permissions for the specified resource
     */
    Flux<Permission> findByResource(String resource);

    /**
     * Find permissions by resource and action
     * @param resource Resource name
     * @param action Action name
     * @return Flux with permissions matching resource and action
     */
    Flux<Permission> findByResourceAndAction(String resource, String action);

    /**
     * Delete permission by identifier
     * @param id Permission identifier
     * @return Mono signaling completion
     */
    Mono<Void> deleteById(String id);

    /**
     * Check if permission code exists
     * @param code Permission code
     * @return Mono with true if exists, false otherwise
     */
    Mono<Boolean> existsByCode(String code);

    /**
     * Count total permissions
     * @return Mono with permission count
     */
    Mono<Long> count();
}
