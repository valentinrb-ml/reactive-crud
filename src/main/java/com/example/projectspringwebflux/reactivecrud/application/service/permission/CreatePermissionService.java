package com.example.projectspringwebflux.reactivecrud.application.service.permission;

import com.example.projectspringwebflux.reactivecrud.domain.model.Permission;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.permission.CreatePermissionUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.PermissionRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CreatePermissionService implements CreatePermissionUseCase {

    private final PermissionRepositoryPort permissionRepositoryPort;

    @Override
    public Mono<Permission> execute(CreatePermissionCommand command) {
        return validatePermissionDoesNotExist(command)
                .then(createPermission(command))
                .flatMap(permissionRepositoryPort::save);
    }

    private Mono<Void> validatePermissionDoesNotExist(CreatePermissionCommand command) {
        return permissionRepositoryPort.existsByCode(command.code())
                .flatMap(exists -> exists
                    ? Mono.error(new IllegalArgumentException("Permission code already exists: " + command.code())) //TODO: don't return code
                    : Mono.empty());
    }

    private Mono<Permission> createPermission(CreatePermissionCommand command) {
        LocalDateTime now = LocalDateTime.now();
        
        Permission permission = new Permission();
        permission.setName(command.name());
        permission.setCode(command.code());
        permission.setDescription(command.description());
        permission.setResource(command.resource());
        permission.setAction(command.action());
        permission.setActive(command.active());
        permission.setCreatedAt(now);
        permission.setUpdatedAt(now);
        
        return Mono.just(permission);
    }
}
