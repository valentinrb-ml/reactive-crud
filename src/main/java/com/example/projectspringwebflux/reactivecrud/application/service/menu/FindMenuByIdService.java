package com.example.projectspringwebflux.reactivecrud.application.service.menu;

import com.example.projectspringwebflux.reactivecrud.domain.model.Menu;
import com.example.projectspringwebflux.reactivecrud.domain.port.in.menu.FindMenuByIdUseCase;
import com.example.projectspringwebflux.reactivecrud.domain.port.out.MenuRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FindMenuByIdService implements FindMenuByIdUseCase {

    private final MenuRepositoryPort menuRepositoryPort;

    @Override
    public Mono<Menu> execute(String menuId) {
        return menuRepositoryPort.findById(menuId);
    }
}
