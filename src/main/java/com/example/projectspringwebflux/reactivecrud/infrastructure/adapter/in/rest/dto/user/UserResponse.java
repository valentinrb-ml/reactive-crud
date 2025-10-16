package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user;

import java.time.LocalDateTime;
import java.util.Set;

/**
 * DTO for user response.
 */
public record UserResponse(
        String id,
        String username,
        String email,
        boolean active,
        Set<String> roleIds,
        String profileId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
