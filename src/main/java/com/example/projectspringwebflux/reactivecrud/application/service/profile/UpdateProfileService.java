package com.example.projectspringwebflux.reactivecrud.application.service.profile;

import com.example.projectspringwebflux.reactivecrud.domain.model.Profile;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.profile.UpdateProfileUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.ProfileRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UpdateProfileService implements UpdateProfileUseCase {

    private final ProfileRepositoryPort profileRepositoryPort;

    @Override
    public Mono<Profile> execute(UpdateProfileCommand command) {
        return profileRepositoryPort.findById(command.id())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Profile not found: " + command.id())))
                .flatMap(existingProfile -> updateProfileFields(existingProfile, command))
                .flatMap(profileRepositoryPort::save);
    }

    private Mono<Profile> updateProfileFields(Profile profile, UpdateProfileCommand command) {
        // Update only non-null fields (partial update)
        if (command.firstName() != null) {
            profile.setFirstName(command.firstName());
        }
        if (command.lastName() != null) {
            profile.setLastName(command.lastName());
        }
        if (command.phoneNumber() != null) {
            profile.setPhoneNumber(command.phoneNumber());
        }
        if (command.address() != null) {
            profile.setAddress(command.address());
        }
        if (command.city() != null) {
            profile.setCity(command.city());
        }
        if (command.country() != null) {
            profile.setCountry(command.country());
        }
        if (command.birthDate() != null) {
            profile.setBirthDate(command.birthDate());
        }
        if (command.avatarUrl() != null) {
            profile.setAvatarUrl(command.avatarUrl());
        }
        
        profile.setUpdatedAt(LocalDateTime.now());
        
        return Mono.just(profile);
    }
}
