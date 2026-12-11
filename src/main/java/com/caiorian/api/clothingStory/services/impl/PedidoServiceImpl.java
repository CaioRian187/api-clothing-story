package com.caiorian.api.clothingStory.services.impl;

import com.caiorian.api.clothingStory.models.dtos.PedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.PedidoResponseDTO;
import com.caiorian.api.clothingStory.models.entities.PedidoEntity;
import com.caiorian.api.clothingStory.models.entities.UsuarioEntity;
import com.caiorian.api.clothingStory.models.mapper.PedidoMapper;
import com.caiorian.api.clothingStory.repositories.PedidoRepository;
import com.caiorian.api.clothingStory.services.PedidoService;
import com.caiorian.api.clothingStory.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final UsuarioService usuarioService;

    @Override
    public PedidoResponseDTO create(PedidoRequestDTO dto) {

        UsuarioEntity cliente = this.usuarioService.findEntityById(dto.clienteId());

        PedidoEntity pedido = PedidoMapper.toEntity(cliente);
        this.pedidoRepository.save(pedido);

        return PedidoMapper.toDtoFromEntity(pedido);
    }

    @Override
    public PedidoEntity findEntityById(UUID pedidoId) {
        return this.pedidoRepository.findEntityById(pedidoId)
                .orElseThrow( () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Pedido não encontrado."
                ));
    }
}
