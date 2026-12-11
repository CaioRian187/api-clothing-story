package com.caiorian.api.clothingStory.models.mapper;

import com.caiorian.api.clothingStory.models.dtos.PedidoResponseDTO;
import com.caiorian.api.clothingStory.models.entities.ItemPedidoEntity;
import com.caiorian.api.clothingStory.models.entities.PedidoEntity;
import com.caiorian.api.clothingStory.models.entities.UsuarioEntity;
import com.caiorian.api.clothingStory.models.enums.StatusPedidoEnum;

import java.math.BigDecimal;

public abstract class PedidoMapper {

    public static PedidoEntity toEntity(UsuarioEntity cliente){
        return new PedidoEntity(
                StatusPedidoEnum.CRIADO,
                BigDecimal.valueOf(0.00),
                cliente
                );
    }

    public static PedidoResponseDTO toDtoFromEntity(PedidoEntity pedidoEntity){
        return new PedidoResponseDTO(
                pedidoEntity.getId(),
                pedidoEntity.getStatusPedido(),
                pedidoEntity.getValorTotal(),
                pedidoEntity.getDataCriacao(),
                pedidoEntity.getDataAtualizacao(),
                pedidoEntity.getCliente().getId(),
                pedidoEntity.getItensPedido()
                        .stream().map(ItemPedidoEntity::getId).toList()
        );
    }
}
