package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * DTO for role response.
 */
public record RoleResponse(
        String id,
        String name,
        String description,
        Set<String> permissionIds,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
