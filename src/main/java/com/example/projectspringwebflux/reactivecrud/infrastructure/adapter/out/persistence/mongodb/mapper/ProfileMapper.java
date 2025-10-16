package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.mapper;

import com.example.projectspringwebflux.reactivecrud.domain.model.Profile;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity.ProfileEntity;

import java.util.function.Function;

/**
 * Functional mapper for Profile Domain Model <-> ProfileEntity conversion.
 * Uses functional programming approach with Function interfaces.
 */
public class ProfileMapper {

    /**
     * Function to convert ProfileEntity to Profile (Domain Model)
     */
    public static final Function<ProfileEntity, Profile> toDomain = entity ->
            new Profile(
                    entity.getId(),
                    entity.getUserId(),
                    entity.getFirstName(),
                    entity.getLastName(),
                    entity.getPhoneNumber(),
                    entity.getAddress(),
                    entity.getCity(),
                    entity.getCountry(),
                    entity.getBirthDate(),
                    entity.getAvatarUrl(),
                    entity.getCreatedAt(),
                    entity.getUpdatedAt()
            );

    /**
     * Function to convert Profile (Domain Model) to ProfileEntity
     */
    public static final Function<Profile, ProfileEntity> toEntity = domain ->
            new ProfileEntity(
                    domain.getId(),
                    domain.getUserId(),
                    domain.getFirstName(),
                    domain.getLastName(),
                    domain.getPhoneNumber(),
                    domain.getAddress(),
                    domain.getCity(),
                    domain.getCountry(),
                    domain.getBirthDate(),
                    domain.getAvatarUrl(),
                    domain.getCreatedAt(),
                    domain.getUpdatedAt()
            );

    // Private constructor to prevent instantiation
    private ProfileMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
}
