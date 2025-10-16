package com.example.projectspringwebflux.reactivecrud.domain.port.in.role;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Use Case: Assign permissions to a role.
 */
public interface AssignPermissionsToRoleUseCase {

    /**
     * Execute permission assignment to role
     * @param command Command with role and permissions data
     * @return Mono with updated role
     */
    Mono<Role> execute(AssignPermissionsCommand command);

    /**
     * Command for permission assignment
     */
    record AssignPermissionsCommand(
            String roleId,
            Set<String> permissionIds
    ) {}
}
