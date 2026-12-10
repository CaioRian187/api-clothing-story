package com.caiorian.api.clothingStory.repositories;

import com.caiorian.api.clothingStory.models.entities.ItemPedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ItemPedidoRepository extends JpaRepository<ItemPedidoEntity, UUID> {
}
