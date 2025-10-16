package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.permission;

import java.time.LocalDateTime;

public record PermissionResponse(
        String id,
        String name,
        String code,
        String description,
        String resource,
        String action,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
