package com.madoutfits.backend.service;

import com.madoutfits.backend.entity.Pedido;
import com.madoutfits.backend.entity.ProdutoPorPedido;
import com.madoutfits.backend.entity.TamanhosProduto;
import com.madoutfits.backend.exception.RegraNegocioException;
import com.madoutfits.backend.exception.RecursoNaoEncontradoException;
import com.madoutfits.backend.repository.PedidoRepository;
import com.madoutfits.backend.repository.ProdutoPorPedidoRepository;
import com.madoutfits.backend.repository.TamanhosProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ProdutoPorPedidoService implements CrudService<ProdutoPorPedido> {

    private final ProdutoPorPedidoRepository repository;
    private final PedidoRepository pedidoRepository;
    private final TamanhosProdutoRepository tamanhosRepository;

    public ProdutoPorPedidoService(ProdutoPorPedidoRepository repository,
                                   PedidoRepository pedidoRepository,
                                   TamanhosProdutoRepository tamanhosRepository) {
        this.repository = repository;
        this.pedidoRepository = pedidoRepository;
        this.tamanhosRepository = tamanhosRepository;
    }

    @Override
    @Transactional
    public ProdutoPorPedido salvar(ProdutoPorPedido item) {
        if (item.getPedido() == null || item.getPedido().getIdPedido() == null) {
            throw new RegraNegocioException("Informe o ID do pedido.");
        }
        if (item.getTamanhoProduto() == null || item.getTamanhoProduto().getIdTamanho() == null) {
            throw new RegraNegocioException("Informe o ID do tamanho do produto.");
        }
        Pedido pedido = pedidoRepository.findById(item.getPedido().getIdPedido())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado."));
        TamanhosProduto tamanho = tamanhosRepository.findById(item.getTamanhoProduto().getIdTamanho())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Tamanho de produto não encontrado."));
        if (item.getQuantidade() == null || item.getQuantidade() <= 0) {
            throw new RegraNegocioException("A quantidade deve ser maior que zero.");
        }
        if (tamanho.getEstoque() < item.getQuantidade()) {
            throw new RegraNegocioException("Estoque insuficiente para o tamanho selecionado.");
        }
        tamanho.setEstoque(tamanho.getEstoque() - item.getQuantidade());
        item.setPedido(pedido);
        item.setTamanhoProduto(tamanho);
        item.setPrecoUnit(tamanho.getProduto().getPreco());
        ProdutoPorPedido salvo = repository.save(item);
        recalcularTotal(pedido);
        return salvo;
    }

    @Override
    public List<ProdutoPorPedido> listarTodos() {
        return repository.findAll();
    }

    @Override
    public ProdutoPorPedido buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Item do pedido não encontrado: " + id));
    }

    @Override
    @Transactional
    public ProdutoPorPedido atualizar(Integer id, ProdutoPorPedido novoItem) {
        ProdutoPorPedido antigo = buscarPorId(id);
        TamanhosProduto tamanhoAntigo = antigo.getTamanhoProduto();
        tamanhoAntigo.setEstoque(tamanhoAntigo.getEstoque() + antigo.getQuantidade());
        repository.delete(antigo);
        novoItem.setIdItem(null);
        ProdutoPorPedido salvo = salvar(novoItem);
        recalcularTotal(antigo.getPedido());
        return salvo;
    }

    @Override
    @Transactional
    public void excluir(Integer id) {
        ProdutoPorPedido item = buscarPorId(id);
        Pedido pedido = item.getPedido();
        TamanhosProduto tamanho = item.getTamanhoProduto();
        tamanho.setEstoque(tamanho.getEstoque() + item.getQuantidade());
        repository.delete(item);
        recalcularTotal(pedido);
    }

    private void recalcularTotal(Pedido pedido) {
        BigDecimal total = repository.findByPedido_IdPedido(pedido.getIdPedido()).stream()
                .map(item -> item.getPrecoUnit().multiply(BigDecimal.valueOf(item.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        pedido.setValorTotal(total);
        pedidoRepository.save(pedido);
    }
}
