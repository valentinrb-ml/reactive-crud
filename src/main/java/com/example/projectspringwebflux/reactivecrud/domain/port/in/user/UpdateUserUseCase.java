package com.example.projectspringwebflux.reactivecrud.domain.port.in.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Use Case: Update an existing user.
 * Follows Command pattern for input data.
 */
public interface UpdateUserUseCase {

    /**
     * Execute user update
     * @param command Command with user update data
     * @return Mono with updated user
     */
    Mono<User> execute(UpdateUserCommand command);

    /**
     * Command for user update
     */
    record UpdateUserCommand(
            String id,
            String username,
            String email,
            String password,
            Boolean active,
            Set<String> roleIds
    ) {}
}
