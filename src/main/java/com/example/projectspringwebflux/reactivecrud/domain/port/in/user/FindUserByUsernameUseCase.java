package com.example.projectspringwebflux.reactivecrud.domain.port.in.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import reactor.core.publisher.Mono;

/**
 * Use Case: Find a user by username.
 */
public interface FindUserByUsernameUseCase {

    /**
     * Execute user search by username
     * @param username Username to search
     * @return Mono with user or empty if not found
     */
    Mono<User> execute(String username);
}
