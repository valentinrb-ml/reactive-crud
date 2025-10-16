package com.example.projectspringwebflux.reactivecrud.application.service.user;

import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.DeleteUserUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

/**
 * Service implementing DeleteUserUseCase.
 * Handles user deletion business logic with reactive approach.
 */
@Service
@RequiredArgsConstructor
public class DeleteUserService implements DeleteUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    public Mono<Void> execute(String userId) {
        return userRepositoryPort.findById(userId)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + userId)))
                .flatMap(user -> userRepositoryPort.deleteById(userId));
    }
}
