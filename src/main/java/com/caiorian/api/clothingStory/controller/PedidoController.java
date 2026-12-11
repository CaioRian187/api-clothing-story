package com.caiorian.api.clothingStory.controller;

import com.caiorian.api.clothingStory.models.dtos.ItemPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO;
import com.caiorian.api.clothingStory.models.dtos.PedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.PedidoResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;

public interface PedidoController {

    @Operation(
            summary = "Criar Pedido",
            responses = {
                    @ApiResponse(responseCode = "201"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> create(PedidoRequestDTO dto);
}
