package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest;

import com.example.projectspringwebflux.reactivecrud.domain.port.in.permission.CreatePermissionUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.permission.FindAllPermissionsUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.permission.FindPermissionByIdUseCase;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.permission.CreatePermissionRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.permission.PermissionResponse;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper.PermissionDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/permissions")
@RequiredArgsConstructor
public class PermissionController {

    private final CreatePermissionUseCase createPermissionUseCase;
    private final FindPermissionByIdUseCase findPermissionByIdUseCase;
    private final FindAllPermissionsUseCase findAllPermissionsUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<PermissionResponse> createPermission(@Valid @RequestBody CreatePermissionRequest request) {
        return Mono.just(request)
                .map(PermissionDtoMapper.toCreateCommand)
                .flatMap(createPermissionUseCase::execute)
                .map(PermissionDtoMapper.toResponse);
    }

    @GetMapping("/{id}")
    public Mono<PermissionResponse> getPermissionById(@PathVariable String id) {
        return findPermissionByIdUseCase.execute(id)
                .map(PermissionDtoMapper.toResponse);
    }

    @GetMapping
    public Flux<PermissionResponse> getAllPermissions(@RequestParam(required = false, defaultValue = "false") boolean activeOnly) {
        return (activeOnly ? findAllPermissionsUseCase.executeActiveOnly() : findAllPermissionsUseCase.execute())
                .map(PermissionDtoMapper.toResponse);
    }
}
