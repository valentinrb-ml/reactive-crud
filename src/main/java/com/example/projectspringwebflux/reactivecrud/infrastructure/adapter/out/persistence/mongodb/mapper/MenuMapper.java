package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.mapper;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.out.persistence.mongodb.entity.MenuEntity;

import java.util.function.Function;

/**
 * Functional mapper for Menu Domain Model <-> MenuEntity conversion.
 * Uses functional programming approach with Function interfaces.
 */
public class MenuMapper {

    /**
     * Function to convert MenuEntity to Menu (Domain Model)
     */
    public static final Function<MenuEntity, Menu> toDomain = entity ->
            new Menu(
                    entity.getId(),
                    entity.getName(),
                    entity.getPath(),
                    entity.getIcon(),
                    entity.getOrder(),
                    entity.getParentId(),
                    entity.getPermissionIds(),
                    entity.isVisible(),
                    entity.isActive(),
                    entity.getCreatedAt(),
                    entity.getUpdatedAt()
            );

    /**
     * Function to convert Menu (Domain Model) to MenuEntity
     */
    public static final Function<Menu, MenuEntity> toEntity = domain ->
            new MenuEntity(
                    domain.getId(),
                    domain.getName(),
                    domain.getPath(),
                    domain.getIcon(),
                    domain.getOrder(),
                    domain.getParentId(),
                    domain.getPermissionIds(),
                    domain.isVisible(),
                    domain.isActive(),
                    domain.getCreatedAt(),
                    domain.getUpdatedAt()
            );

    // Private constructor to prevent instantiation
    private MenuMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
}
