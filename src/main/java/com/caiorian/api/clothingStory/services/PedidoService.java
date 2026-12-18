package com.caiorian.api.clothingStory.services;

import com.caiorian.api.clothingStory.models.dtos.AddItemToPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.PedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.PedidoResponseDTO;
import com.caiorian.api.clothingStory.models.dtos.RemoveItemToPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.entities.PedidoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface PedidoService {
    PedidoResponseDTO create();
    PedidoEntity findEntityById(UUID pedidoId);
    PedidoResponseDTO addItemToPedido(UUID pedidoId, AddItemToPedidoRequestDTO dto);
    PedidoResponseDTO confirmPayPedido(UUID pedidoId);
    PedidoResponseDTO sendPedido(UUID pedidoId);
    PedidoResponseDTO confirmDeliveredPedido(UUID pedidoId);
    PedidoResponseDTO cancelPedido(UUID pedidoId);
    List<PedidoResponseDTO> findAllPedidoByClienteId();
    PedidoResponseDTO removeItemToPedido(RemoveItemToPedidoRequestDTO dto);
    Page<PedidoResponseDTO> findAllPedidos(Pageable pageable);
    PedidoResponseDTO findByPedidoId(UUID pedidoId);
}
