package com.example.projectspringwebflux.reactivecrud.application.service.permission;

import com.example.projectspringwebflux.reactivecrud.domain.model.Permission;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.permission.FindAllPermissionsUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.PermissionRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class FindAllPermissionsService implements FindAllPermissionsUseCase {

    private final PermissionRepositoryPort permissionRepositoryPort;

    @Override
    public Flux<Permission> execute() {
        return permissionRepositoryPort.findAll();
    }

    @Override
    public Flux<Permission> executeActiveOnly() {
        return permissionRepositoryPort.findAllActive();
    }
}
