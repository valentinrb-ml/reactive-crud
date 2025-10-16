package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper;

import com.example.projectspringwebflux.reactivecrud.domain.model.Permission;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.permission.CreatePermissionUseCase;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.permission.CreatePermissionRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.permission.PermissionResponse;

import java.util.function.Function;

public class PermissionDtoMapper {

    public static final Function<CreatePermissionRequest, CreatePermissionUseCase.CreatePermissionCommand> toCreateCommand =
            request -> new CreatePermissionUseCase.CreatePermissionCommand(
                    request.name(),
                    request.code(),
                    request.description(),
                    request.resource(),
                    request.action(),
                    request.active()
            );

    public static final Function<Permission, PermissionResponse> toResponse =
            permission -> new PermissionResponse(
                    permission.getId(),
                    permission.getName(),
                    permission.getCode(),
                    permission.getDescription(),
                    permission.getResource(),
                    permission.getAction(),
                    permission.isActive(),
                    permission.getCreatedAt(),
                    permission.getUpdatedAt()
            );

    private PermissionDtoMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
}
