package com.example.projectspringwebflux.reactivecrud.domain.port.in.menu;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import reactor.core.publisher.Flux;

/**
 * Use Case: Find root menus (menus without parent).
 */
public interface FindRootMenusUseCase {

    Flux<Menu> execute();
    
    Flux<Menu> executeActiveOnly();
}
