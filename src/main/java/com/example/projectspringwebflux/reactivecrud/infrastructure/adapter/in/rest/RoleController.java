package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest;

import com.example.projectspringwebflux.reactivecrud.domain.port.in.role.*;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role.AssignPermissionsRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role.CreateRoleRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role.RoleResponse;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role.UpdateRoleRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper.RoleDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final CreateRoleUseCase createRoleUseCase;
    private final UpdateRoleUseCase updateRoleUseCase;
    private final FindRoleByIdUseCase findRoleByIdUseCase;
    private final FindAllRolesUseCase findAllRolesUseCase;
    private final AssignPermissionsToRoleUseCase assignPermissionsToRoleUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<RoleResponse> createRole(@Valid @RequestBody CreateRoleRequest request) {
        return Mono.just(request)
                .map(RoleDtoMapper.toCreateCommand)
                .flatMap(createRoleUseCase::execute)
                .map(RoleDtoMapper.toResponse);
    }

    @PutMapping("/{id}")
    public Mono<RoleResponse> updateRole(@PathVariable String id, @Valid @RequestBody UpdateRoleRequest request) {
        return Mono.just(RoleDtoMapper.toUpdateCommand.apply(id, request))
                .flatMap(updateRoleUseCase::execute)
                .map(RoleDtoMapper.toResponse);
    }

    @GetMapping("/{id}")
    public Mono<RoleResponse> getRoleById(@PathVariable String id) {
        return findRoleByIdUseCase.execute(id)
                .map(RoleDtoMapper.toResponse);
    }

    @GetMapping
    public Flux<RoleResponse> getAllRoles(@RequestParam(required = false, defaultValue = "false") boolean activeOnly) {
        return (activeOnly ? findAllRolesUseCase.executeActiveOnly() : findAllRolesUseCase.execute())
                .map(RoleDtoMapper.toResponse);
    }

    @PutMapping("/{id}/permissions")
    public Mono<RoleResponse> assignPermissions(@PathVariable String id, @RequestBody AssignPermissionsRequest request) {
        return Mono.just(RoleDtoMapper.toAssignPermissionsCommand.apply(id, request))
                .flatMap(assignPermissionsToRoleUseCase::execute)
                .map(RoleDtoMapper.toResponse);
    }
}
