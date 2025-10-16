package com.example.projectspringwebflux.reactivecrud.domain.port.in.profile;

import com.example.projectspringwebflux.reactivecrud.domain.model.Profile;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

/**
 * Use Case: Update an existing profile.
 */
public interface UpdateProfileUseCase {

    Mono<Profile> execute(UpdateProfileCommand command);

    record UpdateProfileCommand(
            String id,
            String firstName,
            String lastName,
            String phoneNumber,
            String address,
            String city,
            String country,
            LocalDate birthDate,
            String avatarUrl
    ) {}
}
