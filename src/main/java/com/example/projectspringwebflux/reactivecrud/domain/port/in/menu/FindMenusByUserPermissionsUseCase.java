package com.example.projectspringwebflux.reactivecrud.domain.port.in.menu;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import reactor.core.publisher.Flux;

/**
 * Use Case: Find menus accessible by a user based on their permissions.
 * This delegates to GetUserMenusUseCase but provides a menu-centric interface.
 */
public interface FindMenusByUserPermissionsUseCase {

    Flux<Menu> execute(String userId);
}
