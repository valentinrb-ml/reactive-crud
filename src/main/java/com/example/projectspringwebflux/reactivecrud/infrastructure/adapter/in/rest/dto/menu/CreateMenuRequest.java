package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.menu;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Set;

public record CreateMenuRequest(
        @NotBlank(message = "Name is required")
        String name,
        
        @NotBlank(message = "Path is required")
        String path,
        
        String icon,
        
        @NotNull(message = "Order is required")
        Integer order,
        
        String parentId,
        Set<String> permissionIds,
        boolean visible,
        boolean active
) {}
