package com.example.projectspringwebflux.reactivecrud.domain.port.out;

import com.example.projectspringwebflux.reactivecrud.domain.model.Profile;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Port (Interface) for Profile repository operations.
 * Defines the contract for profile persistence without implementation details.
 * Uses reactive types (Mono, Flux) for non-blocking operations.
 */
public interface ProfileRepositoryPort {

    /**
     * Save a new profile or update existing one
     * @param profile Profile to save
     * @return Mono with saved profile
     */
    Mono<Profile> save(Profile profile);

    /**
     * Find profile by unique identifier
     * @param id Profile identifier
     * @return Mono with profile or empty if not found
     */
    Mono<Profile> findById(String id);

    /**
     * Find profile by user identifier
     * @param userId User identifier
     * @return Mono with profile or empty if not found
     */
    Mono<Profile> findByUserId(String userId);

    /**
     * Find all profiles
     * @return Flux with all profiles
     */
    Flux<Profile> findAll();

    /**
     * Find profiles by country
     * @param country Country name
     * @return Flux with profiles from the specified country
     */
    Flux<Profile> findByCountry(String country);

    /**
     * Find profiles by city
     * @param city City name
     * @return Flux with profiles from the specified city
     */
    Flux<Profile> findByCity(String city);

    /**
     * Delete profile by identifier
     * @param id Profile identifier
     * @return Mono signaling completion
     */
    Mono<Void> deleteById(String id);

    /**
     * Delete profile by user identifier
     * @param userId User identifier
     * @return Mono signaling completion
     */
    Mono<Void> deleteByUserId(String userId);

    /**
     * Check if profile exists for user
     * @param userId User identifier
     * @return Mono with true if exists, false otherwise
     */
    Mono<Boolean> existsByUserId(String userId);

    /**
     * Count total profiles
     * @return Mono with profile count
     */
    Mono<Long> count();
}
