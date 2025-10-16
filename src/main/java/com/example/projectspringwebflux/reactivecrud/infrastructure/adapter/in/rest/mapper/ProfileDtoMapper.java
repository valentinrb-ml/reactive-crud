package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper;

import com.example.projectspringwebflux.reactivecrud.domain.model.Profile;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.profile.CreateProfileUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.profile.UpdateProfileUseCase;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.profile.CreateProfileRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.profile.ProfileResponse;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.profile.UpdateProfileRequest;

import java.util.function.BiFunction;
import java.util.function.Function;

public class ProfileDtoMapper {

    public static final Function<CreateProfileRequest, CreateProfileUseCase.CreateProfileCommand> toCreateCommand =
            request -> new CreateProfileUseCase.CreateProfileCommand(
                    request.userId(),
                    request.firstName(),
                    request.lastName(),
                    request.phoneNumber(),
                    request.address(),
                    request.city(),
                    request.country(),
                    request.birthDate(),
                    request.avatarUrl()
            );

    public static final BiFunction<String, UpdateProfileRequest, UpdateProfileUseCase.UpdateProfileCommand> toUpdateCommand =
            (id, request) -> new UpdateProfileUseCase.UpdateProfileCommand(
                    id,
                    request.firstName(),
                    request.lastName(),
                    request.phoneNumber(),
                    request.address(),
                    request.city(),
                    request.country(),
                    request.birthDate(),
                    request.avatarUrl()
            );

    public static final Function<Profile, ProfileResponse> toResponse =
            profile -> new ProfileResponse(
                    profile.getId(),
                    profile.getUserId(),
                    profile.getFirstName(),
                    profile.getLastName(),
                    profile.getFullName(),
                    profile.getPhoneNumber(),
                    profile.getAddress(),
                    profile.getCity(),
                    profile.getCountry(),
                    profile.getBirthDate(),
                    profile.getAvatarUrl(),
                    profile.getCreatedAt(),
                    profile.getUpdatedAt()
            );

    private ProfileDtoMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
}
