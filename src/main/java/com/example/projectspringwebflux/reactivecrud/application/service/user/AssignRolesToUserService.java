package com.example.projectspringwebflux.reactivecrud.application.service.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.AssignRolesToUserUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.RoleRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

/**
 * Service implementing AssignRolesToUserUseCase.
 * Handles role assignment to user with validation.
 */
@Service
@RequiredArgsConstructor
public class AssignRolesToUserService implements AssignRolesToUserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final RoleRepositoryPort roleRepositoryPort;

    @Override
    public Mono<User> execute(AssignRolesCommand command) {
        return validateRolesExist(command)
                .then(userRepositoryPort.findById(command.userId()))
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + command.userId())))
                .flatMap(user -> assignRoles(user, command.roleIds()))
                .flatMap(userRepositoryPort::save);
    }

    private Mono<Void> validateRolesExist(AssignRolesCommand command) {
        return roleRepositoryPort.findByIdIn(command.roleIds())
                .collectList()
                .flatMap(roles -> {
                    if (roles.size() != command.roleIds().size()) {
                        return Mono.error(new IllegalArgumentException("Some roles do not exist"));
                    }
                    return Mono.empty();
                });
    }

    private Mono<User> assignRoles(User user, java.util.Set<String> roleIds) {
        user.setRoleIds(roleIds);
        user.setUpdatedAt(LocalDateTime.now());
        // TODO: Set updatedBy from security context
        return Mono.just(user);
    }
}
