package com.example.projectspringwebflux.reactivecrud.domain.port.in.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import reactor.core.publisher.Flux;

/**
 * Use Case: Find all users in the system.
 */
public interface FindAllUsersUseCase {

    /**
     * Execute search for all users
     * @return Flux with all users
     */
    Flux<User> execute();

    /**
     * Execute search for all active users only
     * @return Flux with active users
     */
    Flux<User> executeActiveOnly();
}
