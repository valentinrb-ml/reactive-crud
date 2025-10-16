package com.example.projectspringwebflux.reactivecrud.domain.port.in.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Use Case: Assign roles to a user.
 */
public interface AssignRolesToUserUseCase {

    /**
     * Execute role assignment to user
     * @param command Command with user and roles data
     * @return Mono with updated user
     */
    Mono<User> execute(AssignRolesCommand command);

    /**
     * Command for role assignment
     */
    record AssignRolesCommand(
            String userId,
            Set<String> roleIds
    ) {}
}
