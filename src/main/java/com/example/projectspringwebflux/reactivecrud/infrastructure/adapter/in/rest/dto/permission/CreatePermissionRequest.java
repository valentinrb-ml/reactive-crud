package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.permission;

import jakarta.validation.constraints.NotBlank;

public record CreatePermissionRequest(
        @NotBlank(message = "Name is required")
        String name,
        
        @NotBlank(message = "Code is required")
        String code,
        
        String description,
        
        @NotBlank(message = "Resource is required")
        String resource,
        
        @NotBlank(message = "Action is required")
        String action,
        
        boolean active
) {}
