package com.caiorian.api.clothingStory.repositories;

import com.caiorian.api.clothingStory.models.entities.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface PedidoRepository extends JpaRepository<PedidoEntity, UUID> {

    @Query("SELECT p FROM PedidoEntity p WHERE p.id = :pedidoId")
    Optional<PedidoEntity> findEntityById(@Param("pedidoId") UUID pedidoId);
}
