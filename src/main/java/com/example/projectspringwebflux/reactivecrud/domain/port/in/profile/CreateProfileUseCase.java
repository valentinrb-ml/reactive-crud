package com.example.projectspringwebflux.reactivecrud.domain.port.in.profile;

import com.example.projectspringwebflux.reactivecrud.domain.model.Profile;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

/**
 * Use Case: Create a new profile for a user.
 */
public interface CreateProfileUseCase {

    Mono<Profile> execute(CreateProfileCommand command);

    record CreateProfileCommand(
            String userId,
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
