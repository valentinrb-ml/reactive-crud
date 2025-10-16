package com.example.projectspringwebflux.reactivecrud.application.service.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.UpdateUserUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

/**
 * Service implementing UpdateUserUseCase.
 * Handles user update business logic with reactive approach.
 */
@Service
@RequiredArgsConstructor
public class UpdateUserService implements UpdateUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    public Mono<User> execute(UpdateUserCommand command) {
        return userRepositoryPort.findById(command.id())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + command.id())))
                .flatMap(existingUser -> updateUserFields(existingUser, command))
                .flatMap(userRepositoryPort::save);
    }

    private Mono<User> updateUserFields(User user, UpdateUserCommand command) {
        // Update only non-null fields (partial update)
        if (command.username() != null) {
            user.setUsername(command.username());
        }
        if (command.email() != null) {
            user.setEmail(command.email());
        }
        if (command.password() != null) {
            user.setPassword(command.password()); // TODO: Hash password with BCrypt
        }
        if (command.active() != null) {
            user.setActive(command.active());
        }
        if (command.roleIds() != null) {
            user.setRoleIds(command.roleIds());
        }
        
        user.setUpdatedAt(LocalDateTime.now());
        // TODO: Set updatedBy from security context
        
        return Mono.just(user);
    }
}
