package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest;

import com.example.projectspringwebflux.reactivecrud.domain.port.in.profile.CreateProfileUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.profile.FindProfileByUserIdUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.profile.UpdateProfileUseCase;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.profile.CreateProfileRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.profile.ProfileResponse;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.profile.UpdateProfileRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper.ProfileDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
public class ProfileController {

    private final CreateProfileUseCase createProfileUseCase;
    private final UpdateProfileUseCase updateProfileUseCase;
    private final FindProfileByUserIdUseCase findProfileByUserIdUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<ProfileResponse> createProfile(@Valid @RequestBody CreateProfileRequest request) {
        return Mono.just(request)
                .map(ProfileDtoMapper.toCreateCommand)
                .flatMap(createProfileUseCase::execute)
                .map(ProfileDtoMapper.toResponse);
    }

    @PutMapping("/{id}")
    public Mono<ProfileResponse> updateProfile(@PathVariable String id, @Valid @RequestBody UpdateProfileRequest request) {
        return Mono.just(ProfileDtoMapper.toUpdateCommand.apply(id, request))
                .flatMap(updateProfileUseCase::execute)
                .map(ProfileDtoMapper.toResponse);
    }

    @GetMapping("/user/{userId}")
    public Mono<ProfileResponse> getProfileByUserId(@PathVariable String userId) {
        return findProfileByUserIdUseCase.execute(userId)
                .map(ProfileDtoMapper.toResponse);
    }
}
