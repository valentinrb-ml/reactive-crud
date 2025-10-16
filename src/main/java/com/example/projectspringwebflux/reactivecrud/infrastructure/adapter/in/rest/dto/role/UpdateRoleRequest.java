package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role;

import java.util.Set;

/**
 * DTO for role update request.
 */
public record UpdateRoleRequest(
        String name,
        String description,
        Set<String> permissionIds,
        Boolean active
) {}
