package com.example.projectspringwebflux.reactivecrud.domain.port.in.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import reactor.core.publisher.Flux;

/**
 * Use Case: Get accessible menus for a user based on their permissions.
 * This is a complex use case that involves:
 * 1. Get user's roles
 * 2. Get permissions from those roles
 * 3. Get menus that require those permissions
 */
public interface GetUserMenusUseCase {

    /**
     * Execute menu retrieval for user
     * @param userId User identifier
     * @return Flux with accessible menus ordered by hierarchy
     */
    Flux<Menu> execute(String userId);
}
