package com.example.projectspringwebflux.reactivecrud.application.service.role;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.role.CreateRoleUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.PermissionRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.RoleRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

/**
 * Service implementing CreateRoleUseCase.
 * Handles role creation business logic with reactive approach.
 */
@Service
@RequiredArgsConstructor
public class CreateRoleService implements CreateRoleUseCase {

    private final RoleRepositoryPort roleRepositoryPort;
    private final PermissionRepositoryPort permissionRepositoryPort;

    @Override
    public Mono<Role> execute(CreateRoleCommand command) {
        return validateRoleDoesNotExist(command)
                .then(validatePermissionsExist(command))
                .then(createRole(command))
                .flatMap(roleRepositoryPort::save);
    }

    private Mono<Void> validateRoleDoesNotExist(CreateRoleCommand command) {
        return roleRepositoryPort.existsByName(command.name())
                .flatMap(exists -> exists
                    ? Mono.error(new IllegalArgumentException("Role name already exists: " + command.name()))
                    : Mono.empty());
    }

    private Mono<Void> validatePermissionsExist(CreateRoleCommand command) {
        if (command.permissionIds() == null || command.permissionIds().isEmpty()) {
            return Mono.empty();
        }
        
        return permissionRepositoryPort.findByIdIn(command.permissionIds())
                .collectList()
                .flatMap(permissions -> {
                    if (permissions.size() != command.permissionIds().size()) {
                        return Mono.error(new IllegalArgumentException("Some permissions do not exist"));
                    }
                    return Mono.empty();
                });
    }

    private Mono<Role> createRole(CreateRoleCommand command) {
        LocalDateTime now = LocalDateTime.now();
        
        Role role = new Role();
        role.setName(command.name());
        role.setDescription(command.description());
        role.setPermissionIds(command.permissionIds());
        role.setActive(command.active());
        role.setCreatedAt(now);
        role.setUpdatedAt(now);
        
        return Mono.just(role);
    }
}
