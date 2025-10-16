package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role;

import jakarta.validation.constraints.NotBlank;
import java.util.Set;

/**
 * DTO for role creation request.
 */
public record CreateRoleRequest(
        @NotBlank(message = "Name is required")
        String name,
        
        String description,
        Set<String> permissionIds,
        boolean active
) {}
