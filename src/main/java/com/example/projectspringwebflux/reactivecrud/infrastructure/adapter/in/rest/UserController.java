package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest;

import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.*;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.menu.MenuResponse;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user.AssignRolesRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user.CreateUserRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user.UpdateUserRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.user.UserResponse;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper.MenuDtoMapper;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper.UserDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final FindUserByIdUseCase findUserByIdUseCase;
    private final FindUserByUsernameUseCase findUserByUsernameUseCase;
    private final FindAllUsersUseCase findAllUsersUseCase;
    private final AssignRolesToUserUseCase assignRolesToUserUseCase;
    private final GetUserMenusUseCase getUserMenusUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<UserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        return Mono.just(request)
                .map(UserDtoMapper.toCreateCommand)
                .flatMap(createUserUseCase::execute)
                .map(UserDtoMapper.toResponse);
    }

    @PutMapping("/{id}")
    public Mono<UserResponse> updateUser(@PathVariable String id, @Valid @RequestBody UpdateUserRequest request) {
        return Mono.just(UserDtoMapper.toUpdateCommand.apply(id, request))
                .flatMap(updateUserUseCase::execute)
                .map(UserDtoMapper.toResponse);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteUser(@PathVariable String id) {
        return deleteUserUseCase.execute(id);
    }

    @GetMapping("/{id}")
    public Mono<UserResponse> getUserById(@PathVariable String id) {
        return findUserByIdUseCase.execute(id)
                .map(UserDtoMapper.toResponse);
    }

    @GetMapping("/username/{username}")
    public Mono<UserResponse> getUserByUsername(@PathVariable String username) {
        return findUserByUsernameUseCase.execute(username)
                .map(UserDtoMapper.toResponse);
    }

    @GetMapping
    public Flux<UserResponse> getAllUsers(@RequestParam(required = false, defaultValue = "false") boolean activeOnly) {
        return (activeOnly ? findAllUsersUseCase.executeActiveOnly() : findAllUsersUseCase.execute())
                .map(UserDtoMapper.toResponse);
    }

    @PutMapping("/{id}/roles")
    public Mono<UserResponse> assignRoles(@PathVariable String id, @RequestBody AssignRolesRequest request) {
        return Mono.just(UserDtoMapper.toAssignRolesCommand.apply(id, request))
                .flatMap(assignRolesToUserUseCase::execute)
                .map(UserDtoMapper.toResponse);
    }

    @GetMapping("/{id}/menus")
    public Flux<MenuResponse> getUserMenus(@PathVariable String id) {
        return getUserMenusUseCase.execute(id)
                .map(MenuDtoMapper.toResponse);
    }
}
