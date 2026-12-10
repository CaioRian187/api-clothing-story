package com.caiorian.api.clothingStory.controller.impl;

import com.caiorian.api.clothingStory.controller.UsuarioController;
import com.caiorian.api.clothingStory.models.dtos.UpdateUsuarioRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.UsuarioResponseDTO;
import com.caiorian.api.clothingStory.services.UsuarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Usuários")
@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioControllerImpl implements UsuarioController {

    private final UsuarioService usuarioService;

    @Override
    @PutMapping("/{usuarioId}")
    public ResponseEntity<UsuarioResponseDTO> update(
            @PathVariable("usuarioId") UUID usuarioId,
            @RequestBody @Valid UpdateUsuarioRequestDTO dto
    ) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(this.usuarioService.update(usuarioId, dto));
    }

    @Override
    @DeleteMapping("/{usuarioId}")
    public ResponseEntity<Void> delete(@PathVariable("usuarioId") UUID usuarioId) {
        this.usuarioService.delete(usuarioId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @Override
    @GetMapping("/findAllUsuarios")
    public ResponseEntity<Page<UsuarioResponseDTO>> findAllUsuarios(
            @RequestParam("page") int page,
            @RequestParam("size") int size
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(this.usuarioService.findAllUsuarios(PageRequest.of(page, size)));
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> findUsuarioById(@PathVariable("id") UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(this.usuarioService.findUsuarioById(id));
    }
}
