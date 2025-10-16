package com.example.projectspringwebflux.reactivecrud.domain.port.in.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Use Case: Create a new user in the system.
 * Follows Command pattern for input data.
 */
public interface CreateUserUseCase {

    /**
     * Execute user creation
     * @param command Command with user creation data
     * @return Mono with created user
     */
    Mono<User> execute(CreateUserCommand command);

    /**
     * Command for user creation
     */
    record CreateUserCommand(
            String username,
            String email,
            String password,
            boolean active,
            Set<String> roleIds
    ) {}
}
