package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import java.util.Set;

/**
 * DTO for user update request.
 */
public record UpdateUserRequest(
        @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
        String username,
        
        @Email(message = "Email must be valid")
        String email,
        
        @Size(min = 6, message = "Password must be at least 6 characters")
        String password,
        
        Boolean active,
        Set<String> roleIds
) {}
