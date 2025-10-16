package com.example.projectspringwebflux.reactivecrud.application.service.menu;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.menu.FindRootMenusUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.MenuRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class FindRootMenusService implements FindRootMenusUseCase {

    private final MenuRepositoryPort menuRepositoryPort;

    @Override
    public Flux<Menu> execute() {
        return menuRepositoryPort.findRootMenus()
                .sort((m1, m2) -> {
                    if (m1.getOrder() == null && m2.getOrder() == null) return 0;
                    if (m1.getOrder() == null) return 1;
                    if (m2.getOrder() == null) return -1;
                    return m1.getOrder().compareTo(m2.getOrder());
                });
    }

    @Override
    public Flux<Menu> executeActiveOnly() {
        return menuRepositoryPort.findRootMenus()
                .filter(menu -> menu.isActive())
                .sort((m1, m2) -> {
                    if (m1.getOrder() == null && m2.getOrder() == null) return 0;
                    if (m1.getOrder() == null) return 1;
                    if (m2.getOrder() == null) return -1;
                    return m1.getOrder().compareTo(m2.getOrder());
                });
    }
}
