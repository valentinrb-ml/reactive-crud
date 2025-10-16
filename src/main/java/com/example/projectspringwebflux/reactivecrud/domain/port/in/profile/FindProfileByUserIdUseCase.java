package com.example.projectspringwebflux.reactivecrud.domain.port.in.profile;

import com.example.projectspringwebflux.reactivecrud.domain.model.Profile;
import reactor.core.publisher.Mono;

/**
 * Use Case: Find a profile by user identifier.
 */
public interface FindProfileByUserIdUseCase {

    Mono<Profile> execute(String userId);
}
