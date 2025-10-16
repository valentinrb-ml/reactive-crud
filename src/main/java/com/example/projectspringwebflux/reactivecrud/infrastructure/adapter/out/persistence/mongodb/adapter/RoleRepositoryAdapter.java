package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.adapter;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.RoleRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.mapper.RoleMapper;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.repository.RoleMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * Adapter implementation of RoleRepositoryPort.
 * Connects domain ports with MongoDB reactive repository.
 * Uses functional mapping for entity-model conversion.
 */
@Component
@RequiredArgsConstructor
public class RoleRepositoryAdapter implements RoleRepositoryPort {

    private final RoleMongoRepository repository;

    @Override
    public Mono<Role> save(Role role) {
        return Mono.just(role)
                .map(RoleMapper.toEntity)
                .flatMap(repository::save)
                .map(RoleMapper.toDomain);
    }

    @Override
    public Mono<Role> findById(String id) {
        return repository.findById(id)
                .map(RoleMapper.toDomain);
    }

    @Override
    public Mono<Role> findByName(String name) {
        return repository.findByName(name)
                .map(RoleMapper.toDomain);
    }

    @Override
    public Flux<Role> findByIdIn(Set<String> ids) {
        return repository.findByIdIn(ids)
                .map(RoleMapper.toDomain);
    }

    @Override
    public Flux<Role> findAll() {
        return repository.findAll()
                .map(RoleMapper.toDomain);
    }

    @Override
    public Flux<Role> findAllActive() {
        return repository.findByActiveTrue()
                .map(RoleMapper.toDomain);
    }

    @Override
    public Flux<Role> findByPermissionId(String permissionId) {
        return repository.findByPermissionIdsContaining(permissionId)
                .map(RoleMapper.toDomain);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return repository.deleteById(id);
    }

    @Override
    public Mono<Boolean> existsByName(String name) {
        return repository.existsByName(name);
    }

    @Override
    public Mono<Long> count() {
        return repository.count();
    }
}
