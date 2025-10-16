package com.example.projectspringwebflux.reactivecrud.application.service.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.FindUserByUsernameUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

/**
 * Service implementing FindUserByUsernameUseCase.
 * Handles user search by username with reactive approach.
 */
@Service
@RequiredArgsConstructor
public class FindUserByUsernameService implements FindUserByUsernameUseCase {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    public Mono<User> execute(String username) {
        return userRepositoryPort.findByUsername(username);
    }
}
