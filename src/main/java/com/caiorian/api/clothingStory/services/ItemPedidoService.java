package com.caiorian.api.clothingStory.services;

import com.caiorian.api.clothingStory.models.dtos.ItemPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface ItemPedidoService {
    ItemPedidoResponseDTO create(ItemPedidoRequestDTO dto);
    List<ItemPedidoResponseDTO> findAllByPedidoId(UUID pedidoId);
    Page<ItemPedidoResponseDTO> findAllItemPedido(Pageable pageable);
}
