package com.caiorian.api.clothingStory.repositories;

import com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO;
import com.caiorian.api.clothingStory.models.entities.ItemPedidoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ItemPedidoRepository extends JpaRepository<ItemPedidoEntity, UUID> {

    @Query("""
        SELECT new com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO(
            ip.id,
            ip.quantidade,
            ip.precoUnitario,
            prod.id,
            prod.nome,
            ped.id
        )
        FROM ItemPedidoEntity ip
        LEFT JOIN ip.produto prod
        LEFT JOIN ip.pedido ped
        WHERE ped.id = :pedidoId
    """)
    Optional<List<ItemPedidoResponseDTO>> findAllByPedidoId(@Param("pedidoId") UUID pedidoId);

    @Query("""
        SELECT new com.caiorian.api.clothingStory.models.dtos.ItemPedidoResponseDTO(
            ip.id,
            ip.quantidade,
            ip.precoUnitario,
            prod.id,
            prod.nome,
            ped.id
        )
        FROM ItemPedidoEntity ip
        LEFT JOIN ip.produto prod
        LEFT JOIN ip.pedido ped
        ORDER BY prod.nome ASC
    """)
    Page<ItemPedidoResponseDTO> findAllItemPedido(Pageable pageable);
}
