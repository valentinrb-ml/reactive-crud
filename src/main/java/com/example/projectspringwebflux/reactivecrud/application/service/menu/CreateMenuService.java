package com.example.projectspringwebflux.reactivecrud.application.service.menu;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.menu.CreateMenuUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.MenuRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.PermissionRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CreateMenuService implements CreateMenuUseCase {

    private final MenuRepositoryPort menuRepositoryPort;
    private final PermissionRepositoryPort permissionRepositoryPort;

    @Override
    public Mono<Menu> execute(CreateMenuCommand command) {
        return validateMenuDoesNotExist(command)
                .then(validatePermissionsExist(command))
                .then(validateParentMenuExists(command))
                .then(createMenu(command))
                .flatMap(menuRepositoryPort::save);
    }

    private Mono<Void> validateMenuDoesNotExist(CreateMenuCommand command) {
        return menuRepositoryPort.existsByPath(command.path())
                .flatMap(exists -> exists
                    ? Mono.error(new IllegalArgumentException("Menu path already exists: " + command.path()))
                    : Mono.empty());
    }

    private Mono<Void> validatePermissionsExist(CreateMenuCommand command) {
        if (command.permissionIds() == null || command.permissionIds().isEmpty()) {
            return Mono.empty();
        }
        
        return permissionRepositoryPort.findByIdIn(command.permissionIds())
                .collectList()
                .flatMap(permissions -> {
                    if (permissions.size() != command.permissionIds().size()) {
                        return Mono.error(new IllegalArgumentException("Some permissions do not exist"));
                    }
                    return Mono.empty();
                });
    }

    private Mono<Void> validateParentMenuExists(CreateMenuCommand command) {
        if (command.parentId() == null) {
            return Mono.empty();
        }
        
        return menuRepositoryPort.findById(command.parentId())
                .switchIfEmpty(Mono.error(new IllegalArgumentException("Parent menu not found: " + command.parentId())))
                .then();
    }

    private Mono<Menu> createMenu(CreateMenuCommand command) {
        LocalDateTime now = LocalDateTime.now();
        
        Menu menu = new Menu();
        menu.setName(command.name());
        menu.setPath(command.path());
        menu.setIcon(command.icon());
        menu.setOrder(command.order());
        menu.setParentId(command.parentId());
        menu.setPermissionIds(command.permissionIds());
        menu.setVisible(command.visible());
        menu.setActive(command.active());
        menu.setCreatedAt(now);
        menu.setUpdatedAt(now);
        
        return Mono.just(menu);
    }
}
