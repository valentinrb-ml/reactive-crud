package com.example.projectspringwebflux.reactivecrud.domain.port.in.menu;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Use Case: Create a new menu in the system.
 */
public interface CreateMenuUseCase {

    Mono<Menu> execute(CreateMenuCommand command);

    record CreateMenuCommand(
            String name,
            String path,
            String icon,
            Integer order,
            String parentId,
            Set<String> permissionIds,
            boolean visible,
            boolean active
    ) {}
}
