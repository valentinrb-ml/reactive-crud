package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.repository;

import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity.ProfileEntity;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Reactive MongoDB Repository for Profile entity.
 * Extends ReactiveMongoRepository for non-blocking database operations.
 */
@Repository
public interface ProfileMongoRepository extends ReactiveMongoRepository<ProfileEntity, String> {

    /**
     * Find profile by user ID
     */
    Mono<ProfileEntity> findByUserId(String userId);

    /**
     * Find profiles by country
     */
    Flux<ProfileEntity> findByCountry(String country);

    /**
     * Find profiles by city
     */
    Flux<ProfileEntity> findByCity(String city);

    /**
     * Delete profile by user ID
     */
    Mono<Void> deleteByUserId(String userId);

    /**
     * Check if profile exists for user
     */
    Mono<Boolean> existsByUserId(String userId);
}
