package com.example.projectspringwebflux.reactivecrud.application.service.profile;

import com.example.projectspringwebflux.reactivecrud.domain.model.Profile;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.profile.CreateProfileUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.ProfileRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CreateProfileService implements CreateProfileUseCase {

    private final ProfileRepositoryPort profileRepositoryPort;
    private final UserRepositoryPort userRepositoryPort;

    @Override
    public Mono<Profile> execute(CreateProfileCommand command) {
        return validateUserExists(command.userId())
                .then(validateProfileDoesNotExist(command.userId()))
                .then(createProfile(command))
                .flatMap(profileRepositoryPort::save);
    }

    private Mono<Void> validateUserExists(String userId) {
        return userRepositoryPort.findById(userId)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + userId)))
                .then();
    }

    private Mono<Void> validateProfileDoesNotExist(String userId) {
        return profileRepositoryPort.existsByUserId(userId)
                .flatMap(exists -> exists
                    ? Mono.error(new IllegalArgumentException("Profile already exists for user: " + userId))
                    : Mono.empty());
    }

    private Mono<Profile> createProfile(CreateProfileCommand command) {
        LocalDateTime now = LocalDateTime.now();
        
        Profile profile = new Profile();
        profile.setUserId(command.userId());
        profile.setFirstName(command.firstName());
        profile.setLastName(command.lastName());
        profile.setPhoneNumber(command.phoneNumber());
        profile.setAddress(command.address());
        profile.setCity(command.city());
        profile.setCountry(command.country());
        profile.setBirthDate(command.birthDate());
        profile.setAvatarUrl(command.avatarUrl());
        profile.setCreatedAt(now);
        profile.setUpdatedAt(now);
        
        return Mono.just(profile);
    }
}
