package com.example.projectspringwebflux.reactivecrud.application.service.role;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.role.FindRoleByIdUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.RoleRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

/**
 * Service implementing FindRoleByIdUseCase.
 * Handles role search by ID with reactive approach.
 */
@Service
@RequiredArgsConstructor
public class FindRoleByIdService implements FindRoleByIdUseCase {

    private final RoleRepositoryPort roleRepositoryPort;

    @Override
    public Mono<Role> execute(String roleId) {
        return roleRepositoryPort.findById(roleId);
    }
}
