package com.example.projectspringwebflux.reactivecrud.application.service.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.CreateUserUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

/**
 * Service implementing CreateUserUseCase.
 * Handles user creation business logic with reactive approach.
 */
@Service
@RequiredArgsConstructor
public class CreateUserService implements CreateUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    public Mono<User> execute(CreateUserCommand command) {
        return validateUserDoesNotExist(command)
                .then(createUser(command))
                .flatMap(userRepositoryPort::save);
    }

    private Mono<Void> validateUserDoesNotExist(CreateUserCommand command) {
        return userRepositoryPort.existsByUsername(command.username())
                .flatMap(exists -> exists 
                    ? Mono.error(new IllegalArgumentException("Username already exists: " + command.username()))
                    : Mono.empty())
                .then(userRepositoryPort.existsByEmail(command.email())
                    .flatMap(exists -> exists
                        ? Mono.error(new IllegalArgumentException("Email already exists: " + command.email()))
                        : Mono.empty()));
    }

    private Mono<User> createUser(CreateUserCommand command) {
        LocalDateTime now = LocalDateTime.now();
        
        User user = new User();
        user.setUsername(command.username());
        user.setEmail(command.email());
        user.setPassword(command.password()); // TODO: Hash password with BCrypt
        user.setActive(command.active());
        user.setRoleIds(command.roleIds());
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        // TODO: Set createdBy from security context
        
        return Mono.just(user);
    }
}
