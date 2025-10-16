package com.example.projectspringwebflux.reactivecrud.application.service.user;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.user.GetUserMenusUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.MenuRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.RoleRepositoryPort;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.UserRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Set;
import java.util.stream.Collectors;

/**
 * Service implementing GetUserMenusUseCase.
 * Complex reactive composition that retrieves accessible menus for a user
 * based on their roles and permissions.
 */
@Service
@RequiredArgsConstructor
public class GetUserMenusService implements GetUserMenusUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final RoleRepositoryPort roleRepositoryPort;
    private final MenuRepositoryPort menuRepositoryPort;

    @Override
    public Flux<Menu> execute(String userId) {
        return userRepositoryPort.findById(userId)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + userId)))
                .flatMapMany(user -> getUserPermissionIds(user.getRoleIds()))
                .collect(Collectors.toSet())
                .flatMapMany(this::getAccessibleMenus);
    }

    /**
     * Get all permission IDs from user's roles
     */
    private Flux<String> getUserPermissionIds(Set<String> roleIds) {
        if (roleIds == null || roleIds.isEmpty()) {
            return Flux.empty();
        }
        
        return roleRepositoryPort.findByIdIn(roleIds)
                .filter(role -> role.isActive())
                .flatMap(role -> Flux.fromIterable(role.getPermissionIds()));
    }

    /**
     * Get menus accessible with the given permissions
     */
    private Flux<Menu> getAccessibleMenus(Set<String> permissionIds) {
        if (permissionIds.isEmpty()) {
            return Flux.empty();
        }
        
        return menuRepositoryPort.findByPermissionIds(permissionIds)
                .filter(menu -> menu.isActive() && menu.isVisible())
                .sort((m1, m2) -> {
                    // Sort by order field
                    if (m1.getOrder() == null && m2.getOrder() == null) return 0;
                    if (m1.getOrder() == null) return 1;
                    if (m2.getOrder() == null) return -1;
                    return m1.getOrder().compareTo(m2.getOrder());
                });
    }
}
