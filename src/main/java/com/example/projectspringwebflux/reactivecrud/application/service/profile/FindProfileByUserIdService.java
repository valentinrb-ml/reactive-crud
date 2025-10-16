package com.example.projectspringwebflux.reactivecrud.application.service.profile;

import com.example.projectspringwebflux.reactivecrud.domain.model.Profile;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.profile.FindProfileByUserIdUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.ProfileRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FindProfileByUserIdService implements FindProfileByUserIdUseCase {

    private final ProfileRepositoryPort profileRepositoryPort;

    @Override
    public Mono<Profile> execute(String userId) {
        return profileRepositoryPort.findByUserId(userId);
    }
}
