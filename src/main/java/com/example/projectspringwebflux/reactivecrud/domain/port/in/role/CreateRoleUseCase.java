package com.example.projectspringwebflux.reactivecrud.domain.port.in.role;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Use Case: Create a new role in the system.
 * Follows Command pattern for input data.
 */
public interface CreateRoleUseCase {

    /**
     * Execute role creation
     * @param command Command with role creation data
     * @return Mono with created role
     */
    Mono<Role> execute(CreateRoleCommand command);

    /**
     * Command for role creation
     */
    record CreateRoleCommand(
            String name,
            String description,
            Set<String> permissionIds,
            boolean active
    ) {}
}
