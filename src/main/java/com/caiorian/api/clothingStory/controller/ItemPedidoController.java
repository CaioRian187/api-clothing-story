package com.caiorian.api.clothingStory.controller;

import com.caiorian.api.clothingStory.models.dtos.ItemPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.UUID;

public interface ItemPedidoController {

    @Operation(
            summary = "Criar Item Pedido",
            responses = {
                    @ApiResponse(responseCode = "201"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<ItemPedidoResponseDTO> create(ItemPedidoRequestDTO dto);

    @Operation(
            summary = "Buscar todos os Itens de um Pedido",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<List<ItemPedidoResponseDTO>> findAllByPedidoId(UUID pedidoId);

    @Operation(
            summary = "Buscar todos os Itens de um Pedido (ADMIN)",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<Page<ItemPedidoResponseDTO>> findAllItemPedido(int page, int size);
}
