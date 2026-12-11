package com.caiorian.api.clothingStory.models.dtos;

import java.math.BigDecimal;
import java.util.UUID;

public record ItemPedidoResponseDTO(
        UUID id,
        Integer quantidade,
        BigDecimal precoUnitario,
        UUID produtoId,
        String nomeProduto,
        UUID pedidoId
) {
}
