package com.example.projectspringwebflux.reactivecrud.domain.port.in.user;

import reactor.core.publisher.Mono;

/**
 * Use Case: Delete a user from the system.
 */
public interface DeleteUserUseCase {

    /**
     * Execute user deletion
     * @param userId User identifier
     * @return Mono signaling completion
     */
    Mono<Void> execute(String userId);
}
