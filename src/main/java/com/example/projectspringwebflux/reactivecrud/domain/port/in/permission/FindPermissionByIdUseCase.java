package com.example.projectspringwebflux.reactivecrud.domain.port.in.permission;

import com.example.projectspringwebflux.reactivecrud.domain.model.Permission;
import reactor.core.publisher.Mono;

/**
 * Use Case: Find a permission by unique identifier.
 */
public interface FindPermissionByIdUseCase {

    Mono<Permission> execute(String permissionId);
}
