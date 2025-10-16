package com.example.projectspringwebflux.reactivecrud.domain.port.out;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Port (Interface) for Role repository operations.
 * Defines the contract for role persistence without implementation details.
 * Uses reactive types (Mono, Flux) for non-blocking operations.
 */
public interface RoleRepositoryPort {

    /**
     * Save a new role or update existing one
     * @param role Role to save
     * @return Mono with saved role
     */
    Mono<Role> save(Role role);

    /**
     * Find role by unique identifier
     * @param id Role identifier
     * @return Mono with role or empty if not found
     */
    Mono<Role> findById(String id);

    /**
     * Find role by name
     * @param name Role name
     * @return Mono with role or empty if not found
     */
    Mono<Role> findByName(String name);

    /**
     * Find roles by identifiers
     * @param ids Set of role identifiers
     * @return Flux with roles
     */
    Flux<Role> findByIdIn(Set<String> ids);

    /**
     * Find all roles
     * @return Flux with all roles
     */
    Flux<Role> findAll();

    /**
     * Find all active roles
     * @return Flux with active roles
     */
    Flux<Role> findAllActive();

    /**
     * Find roles by permission
     * @param permissionId Permission identifier
     * @return Flux with roles containing the specified permission
     */
    Flux<Role> findByPermissionId(String permissionId);

    /**
     * Delete role by identifier
     * @param id Role identifier
     * @return Mono signaling completion
     */
    Mono<Void> deleteById(String id);

    /**
     * Check if role name exists
     * @param name Role name
     * @return Mono with true if exists, false otherwise
     */
    Mono<Boolean> existsByName(String name);

    /**
     * Count total roles
     * @return Mono with role count
     */
    Mono<Long> count();
}
