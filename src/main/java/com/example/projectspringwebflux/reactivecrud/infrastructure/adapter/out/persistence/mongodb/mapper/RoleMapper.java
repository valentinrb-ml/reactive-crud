package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.mapper;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity.RoleEntity;

import java.util.function.Function;

/**
 * Functional mapper for Role Domain Model <-> RoleEntity conversion.
 * Uses functional programming approach with Function interfaces.
 */
public class RoleMapper {

    /**
     * Function to convert RoleEntity to Role (Domain Model)
     */
    public static final Function<RoleEntity, Role> toDomain = entity ->
            new Role(
                    entity.getId(),
                    entity.getName(),
                    entity.getDescription(),
                    entity.getPermissionIds(),
                    entity.isActive(),
                    entity.getCreatedAt(),
                    entity.getUpdatedAt()
            );

    /**
     * Function to convert Role (Domain Model) to RoleEntity
     */
    public static final Function<Role, RoleEntity> toEntity = domain ->
            new RoleEntity(
                    domain.getId(),
                    domain.getName(),
                    domain.getDescription(),
                    domain.getPermissionIds(),
                    domain.isActive(),
                    domain.getCreatedAt(),
                    domain.getUpdatedAt()
            );

    // Private constructor to prevent instantiation
    private RoleMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
}
