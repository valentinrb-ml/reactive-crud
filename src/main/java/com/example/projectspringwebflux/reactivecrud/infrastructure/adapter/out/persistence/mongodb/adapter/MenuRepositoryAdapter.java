package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.adapter;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.MenuRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.mapper.MenuMapper;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.repository.MenuMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Adapter implementation of MenuRepositoryPort.
 * Connects domain ports with MongoDB reactive repository.
 * Uses functional mapping for entity-model conversion.
 */
@Component
@RequiredArgsConstructor
public class MenuRepositoryAdapter implements MenuRepositoryPort {

    private final MenuMongoRepository repository;

    @Override
    public Mono<Menu> save(Menu menu) {
        return Mono.just(menu)
                .map(MenuMapper.toEntity)
                .flatMap(repository::save)
                .map(MenuMapper.toDomain);
    }

    @Override
    public Mono<Menu> findById(String id) {
        return repository.findById(id)
                .map(MenuMapper.toDomain);
    }

    @Override
    public Mono<Menu> findByPath(String path) {
        return repository.findByPath(path)
                .map(MenuMapper.toDomain);
    }

    @Override
    public Flux<Menu> findAll() {
        return repository.findAll()
                .map(MenuMapper.toDomain);
    }

    @Override
    public Flux<Menu> findAllActive() {
        return repository.findByActiveTrue()
                .map(MenuMapper.toDomain);
    }

    @Override
    public Flux<Menu> findAllVisible() {
        return repository.findByVisibleTrue()
                .map(MenuMapper.toDomain);
    }

    @Override
    public Flux<Menu> findByParentId(String parentId) {
        return repository.findByParentId(parentId)
                .map(MenuMapper.toDomain);
    }

    @Override
    public Flux<Menu> findRootMenus() {
        return repository.findByParentIdIsNull()
                .map(MenuMapper.toDomain);
    }

    @Override
    public Flux<Menu> findByPermissionId(String permissionId) {
        return repository.findByPermissionIdsContaining(permissionId)
                .map(MenuMapper.toDomain);
    }

    @Override
    public Flux<Menu> findByPermissionIds(Set<String> permissionIds) {
        return repository.findByPermissionIdsIn(permissionIds)
                .map(MenuMapper.toDomain);
    }

    @Override
    public Flux<Menu> findAllOrderedByOrder() {
        return repository.findAllBy(Sort.by(Sort.Direction.ASC, "order"))
                .map(MenuMapper.toDomain);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return repository.deleteById(id);
    }

    @Override
    public Mono<Boolean> existsByPath(String path) {
        return repository.existsByPath(path);
    }

    @Override
    public Mono<Long> count() {
        return repository.count();
    }
}
