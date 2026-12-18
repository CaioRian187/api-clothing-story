package com.caiorian.api.clothingStory.services.impl;

import com.caiorian.api.clothingStory.models.dtos.AddItemToPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.dtos.PedidoResponseDTO;
import com.caiorian.api.clothingStory.models.dtos.RemoveItemToPedidoRequestDTO;
import com.caiorian.api.clothingStory.models.entities.*;
import com.caiorian.api.clothingStory.models.enums.RoleTypeEnum;
import com.caiorian.api.clothingStory.models.enums.StatusPedidoEnum;
import com.caiorian.api.clothingStory.models.mapper.PedidoMapper;
import com.caiorian.api.clothingStory.repositories.ItemPedidoRepository;
import com.caiorian.api.clothingStory.repositories.PedidoRepository;
import com.caiorian.api.clothingStory.repositories.ProdutoRepository;
import com.caiorian.api.clothingStory.services.AuthenticationService;
import com.caiorian.api.clothingStory.services.PedidoService;
import com.caiorian.api.clothingStory.services.ProdutoService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ItemPedidoRepository itemPedidoRepository;
    private final AuthenticationService authenticationService;
    private final ProdutoService produtoService;
    private final ProdutoRepository produtoRepository;

    @Override
    public PedidoResponseDTO create() {

        UsuarioEntity clienteLogado = this.authenticationService.findLogedUser();

        PedidoEntity pedido = PedidoMapper.toEntity(clienteLogado);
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

    @Override
    @Transactional
    public PedidoResponseDTO addItemToPedido(UUID pedidoId, AddItemToPedidoRequestDTO dto) {

        PedidoEntity pedido = this.findEntityById(pedidoId);
        UsuarioEntity usuarioLogado = this.authenticationService.findLogedUser();

        this.validateIsDonoPedido(pedido, usuarioLogado);

        if (StatusPedidoEnum.CANCELADO.equals(pedido.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível adicionar itens em um pedido cancelado."
            );
        }

        for (UUID id : dto.itensPedidoIds()){
            ItemPedidoEntity item = this.itemPedidoRepository.findById(id)
                    .orElseThrow( () -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Item não encontrado."
                    ));
            item.setPedido(pedido);
            if (!pedido.getItensPedido().contains(item)){
                pedido.getItensPedido().add(item);
            }
        }

        BigDecimal valorTotal = BigDecimal.ZERO;
        for (ItemPedidoEntity itemPedido : pedido.getItensPedido()){
            BigDecimal valorAux = itemPedido.getPrecoUnitario()
                    .multiply(BigDecimal.valueOf(itemPedido.getQuantidade()));
            valorTotal = valorTotal.add(valorAux);
        }

        pedido.setValorTotal(valorTotal);

        PedidoEntity pedidoSalvo = this.pedidoRepository.save(pedido);

        return PedidoMapper.toDtoFromEntity(pedidoSalvo);
    }

    @Override
    @Transactional
    public PedidoResponseDTO confirmPayPedido(UUID pedidoId) {

        PedidoEntity pedidoEntity = this.findEntityById(pedidoId);

        this.validatePedidoIsPago(pedidoEntity);

        if (pedidoEntity.getItensPedido().isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível pagar um pedido que não possui item."
            );
        }

        PedidoEntity pedido = removeItensEstoqueProduto(pedidoEntity);

        pedido.setStatusPedido(StatusPedidoEnum.PAGO);

        PedidoEntity pedidoSalvo = this.pedidoRepository.save(pedido);

        return PedidoMapper.toDtoFromEntity(pedidoSalvo);
    }

    @Override
    @Transactional
    public PedidoResponseDTO sendPedido(UUID pedidoId) {

        UsuarioEntity usuarioLogado = this.authenticationService.findLogedUser();
        this.validateUsuarioIsAdmin(usuarioLogado.getRoles());

        PedidoEntity pedido = this.findEntityById(pedidoId);

        this.validateSendPedido(pedido);

        if (pedido.getItensPedido().isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível enviar um pedido que não possui item."
            );
        }

        pedido.setStatusPedido(StatusPedidoEnum.ENVIADO);

        PedidoEntity pedidoSalvo = this.pedidoRepository.save(pedido);

        return PedidoMapper.toDtoFromEntity(pedidoSalvo);
    }

    @Override
    @Transactional
    public PedidoResponseDTO confirmDeliveredPedido(UUID pedidoId) {

        UsuarioEntity usuarioLogado = this.authenticationService.findLogedUser();
        this.validateUsuarioIsAdmin(usuarioLogado.getRoles());

        PedidoEntity pedido = this.findEntityById(pedidoId);

        this.validatePedidoDelivered(pedido);

        pedido.setStatusPedido(StatusPedidoEnum.ENTREGUE);

        PedidoEntity pedidoSalvo = this.pedidoRepository.save(pedido);

        return PedidoMapper.toDtoFromEntity(pedidoSalvo);
    }

    @Override
    @Transactional
    public PedidoResponseDTO cancelPedido(UUID pedidoId) {

        PedidoEntity pedidoEntity = this.findEntityById(pedidoId);
        UsuarioEntity usuarioLogado = this.authenticationService.findLogedUser();

        this.validateIsDonoPedido(pedidoEntity, usuarioLogado);

        this.validateCancelPedido(pedidoEntity);

        PedidoEntity pedido = addItensEstoqueProdutoInCancel(pedidoEntity);

        pedido.setStatusPedido(StatusPedidoEnum.CANCELADO);
        PedidoEntity pedidoSalvo = this.pedidoRepository.save(pedido);

        return PedidoMapper.toDtoFromEntity(pedidoSalvo);
    }

    @Override
    public List<PedidoResponseDTO> findAllPedidoByClienteId() {
        UsuarioEntity usuarioLogado = this.authenticationService.findLogedUser();
        List<PedidoEntity> listPedido = this.pedidoRepository.findAllPedidoByClienteId(usuarioLogado.getId());

        if (listPedido.isEmpty()){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Nenhum pedido foi encontrado."
            );
        }

        return listPedido.stream().map(PedidoMapper::toDtoFromEntity).toList();
    }

    @Override
    public PedidoResponseDTO removeItemToPedido(RemoveItemToPedidoRequestDTO dto) {

        UsuarioEntity usuarioLogado = this.authenticationService.findLogedUser();
        PedidoEntity pedido = this.findEntityById(dto.pedidoId());

        this.validateIsDonoPedido(pedido, usuarioLogado);

        if (!StatusPedidoEnum.CRIADO.equals(pedido.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Só é possível remover um pedido que já tenha sido criado."
            );
        }

        boolean isRemovido = pedido.getItensPedido()
                .removeIf(item -> item.getId() != null && item.getId().equals(dto.itemPedidoId()));

        if (!isRemovido){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Item do pedido não encontrado."
            );
        }

        BigDecimal valorTotal = pedido.getItensPedido()
                .stream().map(item -> item.getPrecoUnitario()
                        .multiply(BigDecimal.valueOf(item.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        pedido.setValorTotal(valorTotal);

        PedidoEntity pedidoSalvo = this.pedidoRepository.save(pedido);

        return PedidoMapper.toDtoFromEntity(pedidoSalvo);
    }

    @Override
    public Page<PedidoResponseDTO> findAllPedidos(Pageable pageable) {
        return this.pedidoRepository.findAllPedidos(pageable)
                .map(PedidoMapper::toDtoFromEntity);
    }

    @Override
    public PedidoResponseDTO findByPedidoId(UUID pedidoId) {
        PedidoEntity pedidoEntity = this.pedidoRepository.findById(pedidoId)
                .orElseThrow( () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Pedido não encontrado."
                ));

        return PedidoMapper.toDtoFromEntity(pedidoEntity);
    }


    private void validatePedidoIsPago(PedidoEntity pedidoEntity){
        if (StatusPedidoEnum.PAGO.equals(pedidoEntity.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O pedido já está pago."
            );
        }
        if (StatusPedidoEnum.CANCELADO.equals(pedidoEntity.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O pedido foi cancelado não é possível paga-lo."
            );
        }
        if (StatusPedidoEnum.ENVIADO.equals(pedidoEntity.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O pedido Já foi enviado, ou seja, já foi pago."
            );
        }
        if (StatusPedidoEnum.ENTREGUE.equals(pedidoEntity.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível pagar um pedido Já foi entregue, ou seja, já foi pago."
            );
        }
    }

    private void validateSendPedido(PedidoEntity pedido){
        if (StatusPedidoEnum.CRIADO.equals(pedido.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O pedido ainda não foi pago, ou seja, só pode ser enviado após ser pago."
            );
        }
        if (StatusPedidoEnum.CANCELADO.equals(pedido.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível enviar um pedido que foi cancelado."
            );
        }
        if (StatusPedidoEnum.ENVIADO.equals(pedido.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O pedido já foi enviado."
            );
        }
        if (StatusPedidoEnum.ENTREGUE.equals(pedido.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível enviar um pedido que já foi entregue."
            );
        }
    }

    private void validatePedidoDelivered(PedidoEntity pedido){
        if (StatusPedidoEnum.CRIADO.equals(pedido.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível confirmar a entrega, pois o pedido ainda não foi pago e enviado."
            );
        }
        if (StatusPedidoEnum.PAGO.equals(pedido.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível confirmar a entrega, pois o pedido já foi pago mas ainda não foi enviado."
            );
        }
        if (StatusPedidoEnum.CANCELADO.equals(pedido.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível confirmar a entrega de um pedido que já foi cancelado."
            );
        }
        if (StatusPedidoEnum.ENTREGUE.equals(pedido.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O pedido já foi entregue."
            );
        }
    }

    private void validateCancelPedido(PedidoEntity pedidoEntity){
        if (StatusPedidoEnum.CANCELADO.equals(pedidoEntity.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O pedido já foi cancelado."
            );
        }
        if (
                StatusPedidoEnum.ENVIADO.equals(pedidoEntity.getStatusPedido()) ||
                StatusPedidoEnum.ENTREGUE.equals(pedidoEntity.getStatusPedido())
        ){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível cancelar um pedido que já foi enviado ou entregue."
            );
        }
        if (StatusPedidoEnum.CRIADO.equals(pedidoEntity.getStatusPedido())){
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Não é possível cancelar um pedido que ainda não foi pago."
            );
        }
    }

    private void validateUsuarioIsAdmin(Set<RoleEntity> rolesUsuario){
        boolean isAdmin = rolesUsuario != null && rolesUsuario.stream().anyMatch(
                r -> r.getNome().equals(RoleTypeEnum.ROLE_ADMIN));

        if (!isAdmin) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Você não tem permissão de Administrador."
            );
        }
    }

    private PedidoEntity removeItensEstoqueProduto(PedidoEntity pedido){
        for (ItemPedidoEntity itemPedido : pedido.getItensPedido()){
            ProdutoEntity produto = this.produtoService.findEntityById(itemPedido.getProduto().getId());
            if (produto.getEstoque() < itemPedido.getQuantidade()){
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Estoque insuficiente para o produto" + produto.getNome()
                );
            }
            produto.setEstoque(produto.getEstoque() - itemPedido.getQuantidade());
            this.produtoRepository.save(produto);
        }
        return pedido;
    }

    private void validateIsDonoPedido(PedidoEntity pedidoEntity, UsuarioEntity usuarioLogado){
        if (!pedidoEntity.getCliente().getId().equals(usuarioLogado.getId())){
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Você não é dono desse pedido, ou seja, não pode altera-lo."
            );
        }
    }

    private PedidoEntity addItensEstoqueProdutoInCancel(PedidoEntity pedido){
        for (ItemPedidoEntity itemPedido : pedido.getItensPedido()){
            ProdutoEntity produto = this.produtoService.findEntityById(itemPedido.getProduto().getId());
            produto.setEstoque(produto.getEstoque() + itemPedido.getQuantidade());
            this.produtoRepository.save(produto);
        }
        return pedido;
    }
}
