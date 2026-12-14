package com.caiorian.api.clothingStory.controller;

import com.caiorian.api.clothingStory.models.dtos.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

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

    @Operation(
            summary = "Adicionar Itens a um Pedido",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> addItemToPedido(UUID pedidoId, AddItemToPedidoRequestDTO dto);

    @Operation(
            summary = "Pagar pedido",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> payPedido(UUID pedidoId);

    @Operation(
            summary = "Enviar pedido",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> sendPedido(UUID pedidoId);

    @Operation(
            summary = "Confirmar entraga do pedido",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> confirmDeliveredPedido(UUID pedidoId);
}
