package com.example.projectspringwebflux.reactivecrud.domain.port.in.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import reactor.core.publisher.Mono;

/**
 * Use Case: Find a user by unique identifier.
 */
public interface FindUserByIdUseCase {

    /**
     * Execute user search by ID
     * @param userId User identifier
     * @return Mono with user or empty if not found
     */
    Mono<User> execute(String userId);
}
