package com.caiorian.api.clothingStory.models.dtos;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record ItemPedidoRequestDTO(

        @NotNull(message = "Você precisa informar a quantidade de Itens")
        Integer quantidade,

        @NotNull(message = "Você precisa informar o Id do produto")
        UUID produtoId,

        @NotNull(message = "Você precisa informar o Id do pedido")
        UUID pedidoId
) {
}
