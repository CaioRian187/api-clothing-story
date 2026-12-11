package com.caiorian.api.clothingStory.services.impl;

import com.caiorian.api.clothingStory.models.dtos.UpdateUsuarioRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.UsuarioResponseDTO;
import com.caiorian.api.clothingStory.models.entities.UsuarioEntity;
import com.caiorian.api.clothingStory.models.mapper.UsuarioMapper;
import com.caiorian.api.clothingStory.repositories.UsuarioRepository;
import com.caiorian.api.clothingStory.services.UsuarioService;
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
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UsuarioResponseDTO update(UUID usuarioId, UpdateUsuarioRequestDTO dto) {

        UsuarioEntity usuario = this.usuarioRepository.findEntityById(usuarioId)
                .orElseThrow( () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuário não encontrado na base de dados!"
                ));

        UsuarioEntity usuarioAtualizado = this.updateUsuarioByDto(usuario, dto);

        this.usuarioRepository.save(usuarioAtualizado);

        return UsuarioMapper.toDtoFromEntity(usuarioAtualizado);
    }

    @Override
    public void delete(UUID usuarioId) {

        if (!this.usuarioRepository.existsById(usuarioId)){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Usuário não encontrado!"
            );
        }

        this.usuarioRepository.deleteById(usuarioId);
    }

    @Override
    public Page<UsuarioResponseDTO> findAllUsuarios(Pageable pageable) {
        return this.usuarioRepository.findAllUsuarios(pageable);
    }

    @Override
    public UsuarioResponseDTO findUsuarioById(UUID id) {
        return this.usuarioRepository.findUsuarioById(id)
                .orElseThrow( () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuário não encontrado."
                ));
    }

    @Override
    public UsuarioEntity findEntityById(UUID id) {
        return this.usuarioRepository.findEntityById(id)
                .orElseThrow( () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuário não encontrado."
                ));
    }

    private UsuarioEntity updateUsuarioByDto(UsuarioEntity usuario, UpdateUsuarioRequestDTO dto){
        usuario.setNome(dto.nome());
        usuario.setTelefone(dto.telefone());
        usuario.setEmail(dto.email());

        return usuario;
    }
}
