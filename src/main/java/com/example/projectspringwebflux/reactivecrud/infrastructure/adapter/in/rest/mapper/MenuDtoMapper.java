package com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.mapper;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.menu.CreateMenuUseCase;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.menu.CreateMenuRequest;
import com.example.projectspringwebflux.reactivecrud.infrastructure.adapter.in.rest.dto.menu.MenuResponse;

import java.util.function.Function;

public class MenuDtoMapper {

    public static final Function<CreateMenuRequest, CreateMenuUseCase.CreateMenuCommand> toCreateCommand =
            request -> new CreateMenuUseCase.CreateMenuCommand(
                    request.name(),
                    request.path(),
                    request.icon(),
                    request.order(),
                    request.parentId(),
                    request.permissionIds(),
                    request.visible(),
                    request.active()
            );

    public static final Function<Menu, MenuResponse> toResponse =
            menu -> new MenuResponse(
                    menu.getId(),
                    menu.getName(),
                    menu.getPath(),
                    menu.getIcon(),
                    menu.getOrder(),
                    menu.getParentId(),
                    menu.getPermissionIds(),
                    menu.isVisible(),
                    menu.isActive(),
                    menu.getCreatedAt(),
                    menu.getUpdatedAt()
            );

    private MenuDtoMapper() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
}
