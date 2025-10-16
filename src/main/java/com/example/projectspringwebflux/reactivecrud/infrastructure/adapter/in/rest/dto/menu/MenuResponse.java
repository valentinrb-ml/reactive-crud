package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.menu;

import java.time.LocalDateTime;
import java.util.Set;

public record MenuResponse(
        String id,
        String name,
        String path,
        String icon,
        Integer order,
        String parentId,
        Set<String> permissionIds,
        boolean visible,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
