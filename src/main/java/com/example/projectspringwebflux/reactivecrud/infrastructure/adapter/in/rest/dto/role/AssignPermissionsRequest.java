package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role;

import java.util.Set;

/**
 * DTO for assigning permissions to role request.
 */
public record AssignPermissionsRequest(
        Set<String> permissionIds
) {}
