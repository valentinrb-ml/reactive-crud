package com.example.projectspringwebflux.reactivecrud.domain.port.in.menu;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import reactor.core.publisher.Mono;

/**
 * Use Case: Find a menu by unique identifier.
 */
public interface FindMenuByIdUseCase {

    Mono<Menu> execute(String menuId);
}
