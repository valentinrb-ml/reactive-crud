package com.example.projectspringwebflux.reactivecrud.domain.port.in.permission;

import com.example.projectspringwebflux.reactivecrud.domain.model.Permission;
import reactor.core.publisher.Mono;

/**
 * Use Case: Create a new permission in the system.
 */
public interface CreatePermissionUseCase {

    Mono<Permission> execute(CreatePermissionCommand command);

    record CreatePermissionCommand(
            String name,
            String code,
            String description,
            String resource,
            String action,
            boolean active
    ) {}
}
