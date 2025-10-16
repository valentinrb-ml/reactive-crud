package com.example.projectspringwebflux.reactivecrud.domain.port.in.role;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import reactor.core.publisher.Mono;

/**
 * Use Case: Find a role by unique identifier.
 */
public interface FindRoleByIdUseCase {

    /**
     * Execute role search by ID
     * @param roleId Role identifier
     * @return Mono with role or empty if not found
     */
    Mono<Role> execute(String roleId);
}
