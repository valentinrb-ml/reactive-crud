package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.adapter;

import com.example.projectspringwebflux.reactivecrud.domain.model.Permission;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.PermissionRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.mapper.PermissionMapper;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.repository.PermissionMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Adapter implementation of PermissionRepositoryPort.
 * Connects domain ports with MongoDB reactive repository.
 * Uses functional mapping for entity-model conversion.
 */
@Component
@RequiredArgsConstructor
public class PermissionRepositoryAdapter implements PermissionRepositoryPort {

    private final PermissionMongoRepository repository;

    @Override
    public Mono<Permission> save(Permission permission) {
        return Mono.just(permission)
                .map(PermissionMapper.toEntity)
                .flatMap(repository::save)
                .map(PermissionMapper.toDomain);
    }

    @Override
    public Mono<Permission> findById(String id) {
        return repository.findById(id)
                .map(PermissionMapper.toDomain);
    }

    @Override
    public Mono<Permission> findByCode(String code) {
        return repository.findByCode(code)
                .map(PermissionMapper.toDomain);
    }

    @Override
    public Flux<Permission> findByIdIn(Set<String> ids) {
        return repository.findByIdIn(ids)
                .map(PermissionMapper.toDomain);
    }

    @Override
    public Flux<Permission> findAll() {
        return repository.findAll()
                .map(PermissionMapper.toDomain);
    }

    @Override
    public Flux<Permission> findAllActive() {
        return repository.findByActiveTrue()
                .map(PermissionMapper.toDomain);
    }

    @Override
    public Flux<Permission> findByResource(String resource) {
        return repository.findByResource(resource)
                .map(PermissionMapper.toDomain);
    }

    @Override
    public Flux<Permission> findByResourceAndAction(String resource, String action) {
        return repository.findByResourceAndAction(resource, action)
                .map(PermissionMapper.toDomain);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return repository.deleteById(id);
    }

    @Override
    public Mono<Boolean> existsByCode(String code) {
        return repository.existsByCode(code);
    }

    @Override
    public Mono<Long> count() {
        return repository.count();
    }
}
