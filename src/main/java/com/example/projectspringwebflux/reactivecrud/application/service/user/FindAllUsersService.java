package com.example.projectspringwebflux.reactivecrud.application.service.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.FindAllUsersUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

/**
 * Service implementing FindAllUsersUseCase.
 * Handles retrieval of all users with reactive approach.
 */
@Service
@RequiredArgsConstructor
public class FindAllUsersService implements FindAllUsersUseCase {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    public Flux<User> execute() {
        return userRepositoryPort.findAll();
    }

    @Override
    public Flux<User> executeActiveOnly() {
        return userRepositoryPort.findAllActive();
    }
}
