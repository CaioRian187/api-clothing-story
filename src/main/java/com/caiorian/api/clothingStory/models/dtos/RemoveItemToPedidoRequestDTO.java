package com.caiorian.api.clothingStory.models.dtos;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record RemoveItemToPedidoRequestDTO(

        @NotNull(message = "O id do pedido não pode ser nulo.")
        UUID pedidoId,

        @NotNull(message = "O id do item do pedido não pode ser nulo.")
        UUID itemPedidoId
) {
}
