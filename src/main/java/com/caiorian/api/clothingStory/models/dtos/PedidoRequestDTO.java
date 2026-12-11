package com.caiorian.api.clothingStory.models.dtos;

import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record PedidoRequestDTO(
        @NotNull(message = "O Id do cliente não pode ser nulo.")
        UUID clienteId
) {
}
