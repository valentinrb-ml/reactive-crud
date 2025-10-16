package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.repository;

import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity.MenuEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Reactive MongoDB Repository for Menu entity.
 * Extends ReactiveMongoRepository for non-blocking database operations.
 */
@Repository
public interface MenuMongoRepository extends ReactiveMongoRepository<MenuEntity, String> {

    /**
     * Find menu by path
     */
    Mono<MenuEntity> findByPath(String path);

    /**
     * Find all active menus
     */
    Flux<MenuEntity> findByActiveTrue();

    /**
     * Find all visible menus
     */
    Flux<MenuEntity> findByVisibleTrue();

    /**
     * Find menus by parent ID
     */
    Flux<MenuEntity> findByParentId(String parentId);

    /**
     * Find root menus (no parent)
     */
    Flux<MenuEntity> findByParentIdIsNull();

    /**
     * Find menus by permission ID
     */
    @Query("{ 'permissionIds': ?0 }")
    Flux<MenuEntity> findByPermissionIdsContaining(String permissionId);

    /**
     * Find menus by permission IDs (user has access)
     */
    @Query("{ 'permissionIds': { $in: ?0 } }")
    Flux<MenuEntity> findByPermissionIdsIn(Set<String> permissionIds);

    /**
     * Find all menus ordered by order field
     */
    Flux<MenuEntity> findAllBy(Sort sort);

    /**
     * Check if menu path exists
     */
    Mono<Boolean> existsByPath(String path);
}
