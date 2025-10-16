package com.example.projectspringwebflux.reactivecrud.application.service.role;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.role.AssignPermissionsToRoleUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.PermissionRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.RoleRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

/**
 * Service implementing AssignPermissionsToRoleUseCase.
 * Handles permission assignment to role with validation.
 */
@Service
@RequiredArgsConstructor
public class AssignPermissionsToRoleService implements AssignPermissionsToRoleUseCase {

    private final RoleRepositoryPort roleRepositoryPort;
    private final PermissionRepositoryPort permissionRepositoryPort;

    @Override
    public Mono<Role> execute(AssignPermissionsCommand command) {
        return validatePermissionsExist(command)
                .then(roleRepositoryPort.findById(command.roleId()))
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Role not found: " + command.roleId())))
                .flatMap(role -> assignPermissions(role, command.permissionIds()))
                .flatMap(roleRepositoryPort::save);
    }

    private Mono<Void> validatePermissionsExist(AssignPermissionsCommand command) {
        if (command.permissionIds() == null || command.permissionIds().isEmpty()) {
            return Mono.error(new IllegalArgumentException("Permission IDs cannot be empty"));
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

    private Mono<Role> assignPermissions(Role role, java.util.Set<String> permissionIds) {
        role.setPermissionIds(permissionIds);
        role.setUpdatedAt(LocalDateTime.now());
        return Mono.just(role);
    }
}
