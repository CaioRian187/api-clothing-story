package com.caiorian.api.clothingStory.models.dtos;

import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record AddItemToPedidoRequestDTO(

        @NotNull(message = "Você precisa informar os Ids dos Itens do Pedido")
        List<UUID> itensPedidoIds
) {
}
