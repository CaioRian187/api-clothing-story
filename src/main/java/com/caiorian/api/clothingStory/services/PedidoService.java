package com.caiorian.api.clothingStory.services;

import com.caiorian.api.clothingStory.models.entities.PedidoEntity;

import java.util.UUID;

public interface PedidoService {
    PedidoEntity findEntityById(UUID pedidoId);
}
