package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.mapper;

import com.example.projectspringwebflux.reactivecrud.domain.model.Permission;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity.PermissionEntity;

import java.util.function.Function;

/**
 * Functional mapper for Permission Domain Model <-> PermissionEntity conversion.
 * Uses functional programming approach with Function interfaces.
 */
public class PermissionMapper {

    /**
     * Function to convert PermissionEntity to Permission (Domain Model)
     */
    public static final Function<PermissionEntity, Permission> toDomain = entity ->
            new Permission(
                    entity.getId(),
                    entity.getName(),
                    entity.getCode(),
                    entity.getDescription(),
                    entity.getResource(),
                    entity.getAction(),
                    entity.isActive(),
                    entity.getCreatedAt(),
                    entity.getUpdatedAt()
            );

    /**
     * Function to convert Permission (Domain Model) to PermissionEntity
     */
    public static final Function<Permission, PermissionEntity> toEntity = domain ->
            new PermissionEntity(
                    domain.getId(),
                    domain.getName(),
                    domain.getCode(),
                    domain.getDescription(),
                    domain.getResource(),
                    domain.getAction(),
                    domain.isActive(),
                    domain.getCreatedAt(),
                    domain.getUpdatedAt()
            );

    // Private constructor to prevent instantiation
    private PermissionMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
}
