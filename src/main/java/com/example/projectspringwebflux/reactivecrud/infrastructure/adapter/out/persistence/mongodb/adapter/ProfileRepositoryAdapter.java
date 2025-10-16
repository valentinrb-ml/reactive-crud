package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.adapter;

import com.example.projectspringwebflux.reactivecrud.domain.model.Profile;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.ProfileRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.mapper.ProfileMapper;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.repository.ProfileMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Adapter implementation of ProfileRepositoryPort.
 * Connects domain ports with MongoDB reactive repository.
 * Uses functional mapping for entity-model conversion.
 */
@Component
@RequiredArgsConstructor
public class ProfileRepositoryAdapter implements ProfileRepositoryPort {

    private final ProfileMongoRepository repository;

    @Override
    public Mono<Profile> save(Profile profile) {
        return Mono.just(profile)
                .map(ProfileMapper.toEntity)
                .flatMap(repository::save)
                .map(ProfileMapper.toDomain);
    }

    @Override
    public Mono<Profile> findById(String id) {
        return repository.findById(id)
                .map(ProfileMapper.toDomain);
    }

    @Override
    public Mono<Profile> findByUserId(String userId) {
        return repository.findByUserId(userId)
                .map(ProfileMapper.toDomain);
    }

    @Override
    public Flux<Profile> findAll() {
        return repository.findAll()
                .map(ProfileMapper.toDomain);
    }

    @Override
    public Flux<Profile> findByCountry(String country) {
        return repository.findByCountry(country)
                .map(ProfileMapper.toDomain);
    }

    @Override
    public Flux<Profile> findByCity(String city) {
        return repository.findByCity(city)
                .map(ProfileMapper.toDomain);
    }

    @Override
    public Mono<Void> deleteById(String id) {
        return repository.deleteById(id);
    }

    @Override
    public Mono<Void> deleteByUserId(String userId) {
        return repository.deleteByUserId(userId);
    }

    @Override
    public Mono<Boolean> existsByUserId(String userId) {
        return repository.existsByUserId(userId);
    }

    @Override
    public Mono<Long> count() {
        return repository.count();
    }
}
