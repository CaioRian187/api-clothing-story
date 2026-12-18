package com.caiorian.api.clothingStory.controller.impl;

import com.caiorian.api.clothingStory.controller.ItemPedidoController;
import com.caiorian.api.clothingStory.models.dtos.ItemPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO;
import com.caiorian.api.clothingStory.services.ItemPedidoService;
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

@Tag(name = "Item Pedido")
@RestController
@RequestMapping("/itemPedido")
@RequiredArgsConstructor
public class ItemPedidoControllerImpl implements ItemPedidoController {

    private final ItemPedidoService itemPedidoService;

    @Override
    @PostMapping("/create")
    public ResponseEntity<ItemPedidoResponseDTO> create(@RequestBody @Valid ItemPedidoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.itemPedidoService.create(dto));
    }

    @Override
    @GetMapping("findAllByPedidoId/{pedidoId}")
    public ResponseEntity<List<ItemPedidoResponseDTO>> findAllByPedidoId(@PathVariable("pedidoId") UUID pedidoId) {
        return ResponseEntity.status(HttpStatus.OK).body(this.itemPedidoService.findAllByPedidoId(pedidoId));
    }

    @Override
    @GetMapping("/findAllItemPedido")
    public ResponseEntity<Page<ItemPedidoResponseDTO>> findAllItemPedido(
            @RequestParam("page") int page,
            @RequestParam("size") int size
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(this.itemPedidoService.findAllItemPedido(PageRequest.of(page, size)));
    }
}
