package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.profile;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ProfileResponse(
        String id,
        String userId,
        String firstName,
        String lastName,
        String fullName,
        String phoneNumber,
        String address,
        String city,
        String country,
        LocalDate birthDate,
        String avatarUrl,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
