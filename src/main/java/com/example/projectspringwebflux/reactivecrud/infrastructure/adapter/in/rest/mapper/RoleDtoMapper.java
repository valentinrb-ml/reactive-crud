package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper;

import com.example.projectspringwebflux.reactivecrud.domain.model.Role;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.role.AssignPermissionsToRoleUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.role.CreateRoleUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.role.UpdateRoleUseCase;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role.AssignPermissionsRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role.CreateRoleRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role.RoleResponse;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.role.UpdateRoleRequest;

import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * Functional mapper for Role DTO conversions.
 */
public class RoleDtoMapper {

    public static final Function<CreateRoleRequest, CreateRoleUseCase.CreateRoleCommand> toCreateCommand =
            request -> new CreateRoleUseCase.CreateRoleCommand(
                    request.name(),
                    request.description(),
                    request.permissionIds(),
                    request.active()
            );

    public static final BiFunction<String, UpdateRoleRequest, UpdateRoleUseCase.UpdateRoleCommand> toUpdateCommand =
            (id, request) -> new UpdateRoleUseCase.UpdateRoleCommand(
                    id,
                    request.name(),
                    request.description(),
                    request.permissionIds(),
                    request.active()
            );

    public static final BiFunction<String, AssignPermissionsRequest, AssignPermissionsToRoleUseCase.AssignPermissionsCommand> toAssignPermissionsCommand =
            (roleId, request) -> new AssignPermissionsToRoleUseCase.AssignPermissionsCommand(
                    roleId,
                    request.permissionIds()
            );

    public static final Function<Role, RoleResponse> toResponse =
            role -> new RoleResponse(
                    role.getId(),
                    role.getName(),
                    role.getDescription(),
                    role.getPermissionIds(),
                    role.isActive(),
                    role.getCreatedAt(),
                    role.getUpdatedAt()
            );

    private RoleDtoMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
}
