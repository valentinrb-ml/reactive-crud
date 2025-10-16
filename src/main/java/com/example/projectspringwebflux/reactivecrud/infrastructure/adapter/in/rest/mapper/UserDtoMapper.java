package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper;

import com.example.projectspringwebflux.reactivecrud.domain.model.User;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.AssignRolesToUserUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.CreateUserUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.UpdateUserUseCase;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user.AssignRolesRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user.CreateUserRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user.UpdateUserRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user.UserResponse;

import java.util.function.BiFunction;
import java.util.function.Function;

/**
 * Functional mapper for User DTO conversions.
 */
public class UserDtoMapper {

    /**
     * Convert CreateUserRequest to CreateUserCommand
     */
    public static final Function<CreateUserRequest, CreateUserUseCase.CreateUserCommand> toCreateCommand =
            request -> new CreateUserUseCase.CreateUserCommand(
                    request.username(),
                    request.email(),
                    request.password(),
                    request.active(),
                    request.roleIds()
            );

    /**
     * Convert UpdateUserRequest to UpdateUserCommand
     */
    public static final BiFunction<String, UpdateUserRequest, UpdateUserUseCase.UpdateUserCommand> toUpdateCommand =
            (id, request) -> new UpdateUserUseCase.UpdateUserCommand(
                    id,
                    request.username(),
                    request.email(),
                    request.password(),
                    request.active(),
                    request.roleIds()
            );

    /**
     * Convert AssignRolesRequest to AssignRolesCommand
     */
    public static final BiFunction<String, AssignRolesRequest, AssignRolesToUserUseCase.AssignRolesCommand> toAssignRolesCommand =
            (userId, request) -> new AssignRolesToUserUseCase.AssignRolesCommand(
                    userId,
                    request.roleIds()
            );

    /**
     * Convert User to UserResponse
     */
    public static final Function<User, UserResponse> toResponse =
            user -> new UserResponse(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.isActive(),
                    user.getRoleIds(),
                    user.getProfileId(),
                    user.getCreatedAt(),
                    user.getUpdatedAt()
            );

    private UserDtoMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
}
