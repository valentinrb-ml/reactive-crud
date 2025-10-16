package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.mapper;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity.UserEntity;

import java.util.function.Function;

/**
 * Functional mapper for User Domain Model <-> UserEntity conversion.
 * Uses functional programming approach with Function interfaces.
 */
public class UserMapper {

    /**
     * Function to convert UserEntity to User (Domain Model)
     */
    public static final Function<UserEntity, User> toDomain = entity ->
            new User(
                    entity.getId(),
                    entity.getUsername(),
                    entity.getEmail(),
                    entity.getPassword(),
                    entity.isActive(),
                    entity.getRoleIds(),
                    entity.getProfileId(),
                    entity.getCreatedAt(),
                    entity.getUpdatedAt(),
                    entity.getCreatedBy(),
                    entity.getUpdatedBy()
            );

    /**
     * Function to convert User (Domain Model) to UserEntity
     */
    public static final Function<User, UserEntity> toEntity = domain ->
            new UserEntity(
                    domain.getId(),
                    domain.getUsername(),
                    domain.getEmail(),
                    domain.getPassword(),
                    domain.isActive(),
                    domain.getRoleIds(),
                    domain.getProfileId(),
                    domain.getCreatedAt(),
                    domain.getUpdatedAt(),
                    domain.getCreatedBy(),
                    domain.getUpdatedBy()
            );

    // Private constructor to prevent instantiation
    private UserMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
}
