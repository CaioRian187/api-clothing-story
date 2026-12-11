package com.caiorian.api.clothingStory.controller.impl;

import com.caiorian.api.clothingStory.controller.ItemPedidoController;
import com.caiorian.api.clothingStory.models.dtos.ItemPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO;
import com.caiorian.api.clothingStory.services.ItemPedidoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
