package com.example.projectspringwebflux.reactivecrud.application.service.role;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.role.FindAllRolesUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.RoleRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

/**
 * Service implementing FindAllRolesUseCase.
 * Handles retrieval of all roles with reactive approach.
 */
@Service
@RequiredArgsConstructor
public class FindAllRolesService implements FindAllRolesUseCase {

    private final RoleRepositoryPort roleRepositoryPort;

    @Override
    public Flux<Role> execute() {
        return roleRepositoryPort.findAll();
    }

    @Override
    public Flux<Role> executeActiveOnly() {
        return roleRepositoryPort.findAllActive();
    }
}
