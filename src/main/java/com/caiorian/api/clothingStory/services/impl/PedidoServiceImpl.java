package com.caiorian.api.clothingStory.services.impl;

import com.caiorian.api.clothingStory.models.entities.PedidoEntity;
import com.caiorian.api.clothingStory.repositories.PedidoRepository;
import com.caiorian.api.clothingStory.services.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;

    @Override
    public PedidoEntity findEntityById(UUID pedidoId) {
        return this.pedidoRepository.findEntityById(pedidoId)
                .orElseThrow( () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Pedido não encontrado."
                ));
    }
}
