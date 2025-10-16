package com.example.projectspringwebflux.reactivecrud.application.service.permission;

import com.example.projectspringwebflux.reactivecrud.domain.model.Permission;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.permission.FindPermissionByIdUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.PermissionRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FindPermissionByIdService implements FindPermissionByIdUseCase {

    private final PermissionRepositoryPort permissionRepositoryPort;

    @Override
    public Mono<Permission> execute(String permissionId) {
        return permissionRepositoryPort.findById(permissionId);
    }
}
