package com.example.projectspringwebflux.reactivecrud.application.service.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.FindUserByIdUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

/**
 * Service implementing FindUserByIdUseCase.
 * Handles user search by ID with reactive approach.
 */
@Service
@RequiredArgsConstructor
public class FindUserByIdService implements FindUserByIdUseCase {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    public Mono<User> execute(String userId) {
        return userRepositoryPort.findById(userId);
    }
}
