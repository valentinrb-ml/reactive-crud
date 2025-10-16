package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.profile;

import java.time.LocalDate;

public record UpdateProfileRequest(
        String firstName,
        String lastName,
        String phoneNumber,
        String address,
        String city,
        String country,
        LocalDate birthDate,
        String avatarUrl
) {}
