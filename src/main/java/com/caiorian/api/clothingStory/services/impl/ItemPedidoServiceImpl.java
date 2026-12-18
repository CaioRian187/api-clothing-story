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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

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

    @Override
    public List<ItemPedidoResponseDTO> findAllByPedidoId(UUID pedidoId) {
        return this.itemPedidoRepository.findAllByPedidoId(pedidoId)
                .orElseThrow( () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Nenhum item encontrado no pedido"
                ));
    }

    @Override
    public Page<ItemPedidoResponseDTO> findAllItemPedido(Pageable pageable) {
        return this.itemPedidoRepository.findAllItemPedido(pageable);
    }
}
