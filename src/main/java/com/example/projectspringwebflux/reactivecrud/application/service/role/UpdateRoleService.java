package com.example.projectspringwebflux.reactivecrud.application.service.role;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.role.UpdateRoleUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.PermissionRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.RoleRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

/**
 * Service implementing UpdateRoleUseCase.
 * Handles role update business logic with reactive approach.
 */
@Service
@RequiredArgsConstructor
public class UpdateRoleService implements UpdateRoleUseCase {

    private final RoleRepositoryPort roleRepositoryPort;
    private final PermissionRepositoryPort permissionRepositoryPort;

    @Override
    public Mono<Role> execute(UpdateRoleCommand command) {
        return roleRepositoryPort.findById(command.id())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Role not found: " + command.id())))
                .flatMap(existingRole -> validateAndUpdateRole(existingRole, command))
                .flatMap(roleRepositoryPort::save);
    }

    private Mono<Role> validateAndUpdateRole(Role role, UpdateRoleCommand command) {
        return validatePermissionsIfProvided(command)
                .then(Mono.just(role))
                .flatMap(r -> updateRoleFields(r, command));
    }

    private Mono<Void> validatePermissionsIfProvided(UpdateRoleCommand command) {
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

    private Mono<Role> updateRoleFields(Role role, UpdateRoleCommand command) {
        // Update only non-null fields (partial update)
        if (command.name() != null) {
            role.setName(command.name());
        }
        if (command.description() != null) {
            role.setDescription(command.description());
        }
        if (command.permissionIds() != null) {
            role.setPermissionIds(command.permissionIds());
        }
        if (command.active() != null) {
            role.setActive(command.active());
        }
        
        role.setUpdatedAt(LocalDateTime.now());
        
        return Mono.just(role);
    }
}
