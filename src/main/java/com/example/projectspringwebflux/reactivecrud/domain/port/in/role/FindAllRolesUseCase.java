package com.example.projectspringwebflux.reactivecrud.domain.port.in.role;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import reactor.core.publisher.Flux;

/**
 * Use Case: Find all roles in the system.
 */
public interface FindAllRolesUseCase {

    /**
     * Execute search for all roles
     * @return Flux with all roles
     */
    Flux<Role> execute();

    /**
     * Execute search for all active roles only
     * @return Flux with active roles
     */
    Flux<Role> executeActiveOnly();
}
