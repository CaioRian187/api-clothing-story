package com.caiorian.api.clothingStory.models.dtos;

import com.caiorian.api.clothingStory.models.enums.StatusPedidoEnum;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record PedidoResponseDTO(
        UUID id,
        StatusPedidoEnum statusPedido,
        BigDecimal valorTotal,
        LocalDateTime dataCriacao,
        LocalDateTime dataAtualizacao,
        UUID clienteId,
        List<UUID> itensPedidosIds
) {
}
