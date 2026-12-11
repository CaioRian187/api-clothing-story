package com.caiorian.api.clothingStory.services;

import com.caiorian.api.clothingStory.models.dtos.ItemPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO;

public interface ItemPedidoService {
    ItemPedidoResponseDTO create(ItemPedidoRequestDTO dto);
}
