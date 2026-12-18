package com.caiorian.api.clothingStory.controller.impl;

import com.caiorian.api.clothingStory.controller.PedidoController;
import com.caiorian.api.clothingStory.models.dtos.AddItemToPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.PedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.PedidoResponseDTO;
import com.caiorian.api.clothingStory.models.dtos.RemoveItemToPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.entities.PedidoEntity;
import com.caiorian.api.clothingStory.services.PedidoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Pedido")
@RestController
@RequestMapping("/pedido")
@RequiredArgsConstructor
public class PedidoControllerImpl implements PedidoController {

    private final PedidoService pedidoService;

    @Override
    @PostMapping("/create")
    public ResponseEntity<PedidoResponseDTO> create() {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.pedidoService.create());
    }

    @Override
    @PutMapping("/addItemToPedido/{pedidoId}")
    public ResponseEntity<PedidoResponseDTO> addItemToPedido(
            @PathVariable("pedidoId") UUID pedidoId,
            @RequestBody @Valid AddItemToPedidoRequestDTO dto
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(this.pedidoService.addItemToPedido(pedidoId, dto));
    }

    @Override
    @PutMapping("/confirmPayPedido/{pedidoId}")
    public ResponseEntity<PedidoResponseDTO> confirmPayPedido(@PathVariable("pedidoId") UUID pedidoId) {
        return ResponseEntity.status(HttpStatus.OK).body(this.pedidoService.confirmPayPedido(pedidoId));
    }

    @Override
    @PutMapping("sendPedido/{pedidoId}")
    public ResponseEntity<PedidoResponseDTO> sendPedido(@PathVariable("pedidoId") UUID pedidoId) {
        return ResponseEntity.status(HttpStatus.OK).body(this.pedidoService.sendPedido(pedidoId));
    }

    @Override
    @PutMapping("confirmDeliveredPedido/{pedidoId}")
    public ResponseEntity<PedidoResponseDTO> confirmDeliveredPedido(@PathVariable("pedidoId") UUID pedidoId) {
        return ResponseEntity.status(HttpStatus.OK).body(this.pedidoService.confirmDeliveredPedido(pedidoId));
    }

    @Override
    @PutMapping("/cancelPedido/{pedidoId}")
    public ResponseEntity<PedidoResponseDTO> cancelPedido(@PathVariable("pedidoId") UUID pedidoId) {
        return ResponseEntity.status(HttpStatus.OK).body(this.pedidoService.cancelPedido(pedidoId));
    }

    @Override
    @GetMapping("/findAllPedidoByClienteId")
    public ResponseEntity<List<PedidoResponseDTO>> findAllPedidoByClienteId() {
        return ResponseEntity.status(HttpStatus.OK).body(this.pedidoService.findAllPedidoByClienteId());
    }

    @Override
    @PutMapping("/removeItemToPedido")
    public ResponseEntity<PedidoResponseDTO> removeItemToPedido(@RequestBody @Valid RemoveItemToPedidoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.OK).body(this.pedidoService.removeItemToPedido(dto));
    }

    @Override
    @GetMapping("/findAllPedidos")
    public ResponseEntity<Page<PedidoResponseDTO>> findAllPedidos(
            @RequestParam("page") int page,
            @RequestParam("size") int size
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(this.pedidoService.findAllPedidos(PageRequest.of(page, size)));
    }

    @Override
    @GetMapping("/findByPedidoId{pedidoId}")
    public ResponseEntity<PedidoResponseDTO> findByPedidoId(@PathVariable("pedidoId") UUID pedidoId) {
        return ResponseEntity.status(HttpStatus.OK).body(this.pedidoService.findByPedidoId(pedidoId));
    }
}
