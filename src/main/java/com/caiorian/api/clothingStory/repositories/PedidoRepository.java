package com.caiorian.api.clothingStory.repositories;

import com.caiorian.api.clothingStory.models.entities.PedidoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PedidoRepository extends JpaRepository<PedidoEntity, UUID> {

    @Query("SELECT p FROM PedidoEntity p WHERE p.id = :pedidoId")
    Optional<PedidoEntity> findEntityById(@Param("pedidoId") UUID pedidoId);

    @Query("""
        SELECT DISTINCT p
        FROM PedidoEntity p
        LEFT JOIN FETCH p.itensPedido
        WHERE p.cliente.id = :clienteId
        ORDER BY p.dataCriacao ASC
    """)
    List<PedidoEntity> findAllPedidoByClienteId(@Param("clienteId") UUID clienteId);

    @Query("SELECT p FROM PedidoEntity p")
    Page<PedidoEntity> findAllPedidos(Pageable pageable);
}
