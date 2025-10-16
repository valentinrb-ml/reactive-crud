package com.example.projectspringwebflux.reactivecrud.domain.port.in.permission;

import com.example.projectspringwebflux.reactivecrud.domain.model.Permission;
import reactor.core.publisher.Flux;

/**
 * Use Case: Find all permissions in the system.
 */
public interface FindAllPermissionsUseCase {

    Flux<Permission> execute();

    Flux<Permission> executeActiveOnly();
}
