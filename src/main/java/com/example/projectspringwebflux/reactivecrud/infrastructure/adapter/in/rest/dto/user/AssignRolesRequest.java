package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user;

import java.util.Set;

/**
 * DTO for assigning roles to user request.
 */
public record AssignRolesRequest(
        Set<String> roleIds
) {}
