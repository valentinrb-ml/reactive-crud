package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.adapter;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.UserRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.mapper.UserMapper;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.repository.UserMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Adapter implementation of UserRepositoryPort.
 * Connects domain ports with MongoDB reactive repository.
 * Uses functional mapping for entity-model conversion.
 */
@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final UserMongoRepository repository;

    @Override
    public Mono<User> save(User user) {
        return Mono.just(user)
                .map(UserMapper.toEntity)
                .flatMap(repository::save)
                .map(UserMapper.toDomain);
    }

    @Override
    public Mono<User> findById(String id) {
        return repository.findById(id)
                .map(UserMapper.toDomain);
    }

    @Override
    public Mono<User> findByUsername(String username) {
        return repository.findByUsername(username)
                .map(UserMapper.toDomain);
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return repository.findByEmail(email)
                .map(UserMapper.toDomain);
    }

    @Override
    public Flux<User> findAll() {
        return repository.findAll()
                .map(UserMapper.toDomain);
    }

    @Override
    public Flux<User> findAllActive() {
        return repository.findByActiveTrue()
                .map(UserMapper.toDomain);
    }

    @Override
    public Flux<User> findByRoleId(String roleId) {
        return repository.findByRoleIdsContaining(roleId)
                .map(UserMapper.toDomain);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return repository.deleteById(id);
    }

    @Override
    public Mono<Boolean> existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public Mono<Long> count() {
        return repository.count();
    }
}
