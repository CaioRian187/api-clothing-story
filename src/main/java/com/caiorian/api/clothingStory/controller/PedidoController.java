package com.caiorian.api.clothingStory.controller;

import com.caiorian.api.clothingStory.models.dtos.*;
import com.caiorian.api.clothingStory.models.entities.PedidoEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.util.List;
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
    ResponseEntity<PedidoResponseDTO> create();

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
            summary = "Confirmar pagamento do pedido (ADMIN)",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> confirmPayPedido(UUID pedidoId);

    @Operation(
            summary = "Confirmar envio do pedido (ADMIN)",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> sendPedido(UUID pedidoId);

    @Operation(
            summary = "Confirmar entraga do pedido (ADMIN)",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> confirmDeliveredPedido(UUID pedidoId);

    @Operation(
            summary = "Cancelar pedido",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> cancelPedido(UUID pedidoId);

    @Operation(
            summary = "Buscar todos os pedidos de um cliente",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<List<PedidoResponseDTO>> findAllPedidoByClienteId();

    @Operation(
            summary = "Remover item do pedido",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "400"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> removeItemToPedido(RemoveItemToPedidoRequestDTO dto);

    @Operation(
            summary = "Buscar todos os pedidos (ADMIN)",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<Page<PedidoResponseDTO>> findAllPedidos(int page, int size);

    @Operation(
            summary = "Buscar pedido por id",
            responses = {
                    @ApiResponse(responseCode = "200"),
                    @ApiResponse(responseCode = "404"),
                    @ApiResponse(responseCode = "500")
            }
    )
    ResponseEntity<PedidoResponseDTO> findByPedidoId(UUID pedidoId);
}
