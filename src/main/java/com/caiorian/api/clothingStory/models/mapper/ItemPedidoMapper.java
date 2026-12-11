package com.caiorian.api.clothingStory.models.mapper;

import com.caiorian.api.clothingStory.models.dtos.ItemPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO;
import com.caiorian.api.clothingStory.models.entities.ItemPedidoEntity;
import com.caiorian.api.clothingStory.models.entities.PedidoEntity;
import com.caiorian.api.clothingStory.models.entities.ProdutoEntity;

public abstract class ItemPedidoMapper {

    public static ItemPedidoEntity toEntityFromDto(
            ItemPedidoRequestDTO dto,
            ProdutoEntity produtoEntity,
            PedidoEntity pedidoEntity
    ){
        return new ItemPedidoEntity(
                dto.quantidade(),
                produtoEntity.getPreco(),
                produtoEntity,
                pedidoEntity
        );
    }

    public static ItemPedidoResponseDTO toDtoFromEntity(ItemPedidoEntity itemPedidoEntity){
        return new ItemPedidoResponseDTO(
                itemPedidoEntity.getId(),
                itemPedidoEntity.getQuantidade(),
                itemPedidoEntity.getPrecoUnitario(),
                itemPedidoEntity.getProduto().getId(),
                itemPedidoEntity.getProduto().getNome(),
                itemPedidoEntity.getPedido().getId()
        );
    }
}
