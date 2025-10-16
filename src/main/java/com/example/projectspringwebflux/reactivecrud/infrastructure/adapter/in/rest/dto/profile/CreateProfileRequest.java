package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.profile;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record CreateProfileRequest(
        @NotBlank(message = "User ID is required")
        String userId,
        
        @NotBlank(message = "First name is required")
        String firstName,
        
        @NotBlank(message = "Last name is required")
        String lastName,
        
        String phoneNumber,
        String address,
        String city,
        String country,
        LocalDate birthDate,
        String avatarUrl
) {}
