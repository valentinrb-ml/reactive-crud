package com.example.projectspringwebflux.reactivecrud.domain.port.out;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Port (Interface) for Menu repository operations.
 * Defines the contract for menu persistence without implementation details.
 * Uses reactive types (Mono, Flux) for non-blocking operations.
 */
public interface MenuRepositoryPort {

    /**
     * Save a new menu or update existing one
     * @param menu Menu to save
     * @return Mono with saved menu
     */
    Mono<Menu> save(Menu menu);

    /**
     * Find menu by unique identifier
     * @param id Menu identifier
     * @return Mono with menu or empty if not found
     */
    Mono<Menu> findById(String id);

    /**
     * Find menu by path
     * @param path Menu path
     * @return Mono with menu or empty if not found
     */
    Mono<Menu> findByPath(String path);

    /**
     * Find all menus
     * @return Flux with all menus
     */
    Flux<Menu> findAll();

    /**
     * Find all active menus
     * @return Flux with active menus
     */
    Flux<Menu> findAllActive();

    /**
     * Find all visible menus
     * @return Flux with visible menus
     */
    Flux<Menu> findAllVisible();

    /**
     * Find menus by parent identifier (sub-menus)
     * @param parentId Parent menu identifier
     * @return Flux with child menus
     */
    Flux<Menu> findByParentId(String parentId);

    /**
     * Find root menus (no parent)
     * @return Flux with root menus
     */
    Flux<Menu> findRootMenus();

    /**
     * Find menus by permission
     * @param permissionId Permission identifier
     * @return Flux with menus requiring the specified permission
     */
    Flux<Menu> findByPermissionId(String permissionId);

    /**
     * Find menus accessible by user permissions
     * @param permissionIds Set of permission identifiers
     * @return Flux with accessible menus
     */
    Flux<Menu> findByPermissionIds(Set<String> permissionIds);

    /**
     * Find all menus ordered by order field
     * @return Flux with ordered menus
     */
    Flux<Menu> findAllOrderedByOrder();

    /**
     * Delete menu by identifier
     * @param id Menu identifier
     * @return Mono signaling completion
     */
    Mono<Void> deleteById(String id);

    /**
     * Check if menu path exists
     * @param path Menu path
     * @return Mono with true if exists, false otherwise
     */
    Mono<Boolean> existsByPath(String path);

    /**
     * Count total menus
     * @return Mono with menu count
     */
    Mono<Long> count();
}
