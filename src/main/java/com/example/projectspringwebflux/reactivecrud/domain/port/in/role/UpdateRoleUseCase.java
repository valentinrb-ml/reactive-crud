package com.example.projectspringwebflux.reactivecrud.domain.port.in.role;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Use Case: Update an existing role.
 * Follows Command pattern for input data.
 */
public interface UpdateRoleUseCase {

    /**
     * Execute role update
     * @param command Command with role update data
     * @return Mono with updated role
     */
    Mono<Role> execute(UpdateRoleCommand command);

    /**
     * Command for role update
     */
    record UpdateRoleCommand(
            String id,
            String name,
            String description,
            Set<String> permissionIds,
            Boolean active
    ) {}
}
