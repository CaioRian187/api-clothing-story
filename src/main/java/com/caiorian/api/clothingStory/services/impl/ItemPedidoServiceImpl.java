package com.caiorian.api.clothingStory.services.impl;

import com.caiorian.api.clothingStory.models.dtos.ItemPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO;
import com.caiorian.api.clothingStory.models.entities.ItemPedidoEntity;
import com.caiorian.api.clothingStory.models.entities.PedidoEntity;
import com.caiorian.api.clothingStory.models.entities.ProdutoEntity;
import com.caiorian.api.clothingStory.models.mapper.ItemPedidoMapper;
import com.caiorian.api.clothingStory.repositories.ItemPedidoRepository;
import com.caiorian.api.clothingStory.services.ItemPedidoService;
import com.caiorian.api.clothingStory.services.PedidoService;
import com.caiorian.api.clothingStory.services.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ItemPedidoServiceImpl implements ItemPedidoService {

    private final ItemPedidoRepository itemPedidoRepository;
    private final ProdutoService produtoService;
    private final PedidoService pedidoService;

    @Override
    public ItemPedidoResponseDTO create(ItemPedidoRequestDTO dto) {

        ProdutoEntity produto = this.produtoService.findEntityById(dto.produtoId());
        PedidoEntity pedido = this.pedidoService.findEntityById(dto.pedidoId());

        ItemPedidoEntity itemPedido = ItemPedidoMapper.toEntityFromDto(dto, produto, pedido);
        this.itemPedidoRepository.save(itemPedido);

        return ItemPedidoMapper.toDtoFromEntity(itemPedido);
    }
}
