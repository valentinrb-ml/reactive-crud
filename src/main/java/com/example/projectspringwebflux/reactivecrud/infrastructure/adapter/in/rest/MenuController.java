package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest;

import com.example.projectspringwebflux.reactivecrud.domain.port.in.menu.CreateMenuUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.menu.FindMenuByIdUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.menu.FindMenusByUserPermissionsUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.menu.FindRootMenusUseCase;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.menu.CreateMenuRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.menu.MenuResponse;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper.MenuDtoMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/menus")
@RequiredArgsConstructor
public class MenuController {

    private final CreateMenuUseCase createMenuUseCase;
    private final FindMenuByIdUseCase findMenuByIdUseCase;
    private final FindMenusByUserPermissionsUseCase findMenusByUserPermissionsUseCase;
    private final FindRootMenusUseCase findRootMenusUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<MenuResponse> createMenu(@Valid @RequestBody CreateMenuRequest request) {
        return Mono.just(request)
                .map(MenuDtoMapper.toCreateCommand)
                .flatMap(createMenuUseCase::execute)
                .map(MenuDtoMapper.toResponse);
    }

    @GetMapping("/{id}")
    public Mono<MenuResponse> getMenuById(@PathVariable String id) {
        return findMenuByIdUseCase.execute(id)
                .map(MenuDtoMapper.toResponse);
    }

    @GetMapping("/user/{userId}")
    public Flux<MenuResponse> getMenusByUserPermissions(@PathVariable String userId) {
        return findMenusByUserPermissionsUseCase.execute(userId)
                .map(MenuDtoMapper.toResponse);
    }

    @GetMapping("/root")
    public Flux<MenuResponse> getRootMenus(@RequestParam(required = false, defaultValue = "false") boolean activeOnly) {
        return (activeOnly ? findRootMenusUseCase.executeActiveOnly() : findRootMenusUseCase.execute())
                .map(MenuDtoMapper.toResponse);
    }
}
