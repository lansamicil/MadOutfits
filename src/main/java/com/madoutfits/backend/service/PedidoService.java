package com.madoutfits.backend.service;

import com.madoutfits.backend.entity.Cliente;
import com.madoutfits.backend.entity.Endereco;
import com.madoutfits.backend.entity.Pedido;
import com.madoutfits.backend.exception.RegraNegocioException;
import com.madoutfits.backend.exception.RecursoNaoEncontradoException;
import com.madoutfits.backend.repository.ClienteRepository;
import com.madoutfits.backend.repository.EnderecoRepository;
import com.madoutfits.backend.repository.PedidoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class PedidoService implements CrudService<Pedido> {

    private final PedidoRepository repository;
    private final ClienteRepository clienteRepository;
    private final EnderecoRepository enderecoRepository;

    public PedidoService(PedidoRepository repository, ClienteRepository clienteRepository,
                         EnderecoRepository enderecoRepository) {
        this.repository = repository;
        this.clienteRepository = clienteRepository;
        this.enderecoRepository = enderecoRepository;
    }

    @Override
    @Transactional
    public Pedido salvar(Pedido pedido) {
        validarEAssociar(pedido);
        if (pedido.getDataPedido() == null) pedido.setDataPedido(LocalDate.now());
        if (pedido.getValorTotal() == null) pedido.setValorTotal(BigDecimal.ZERO);
        if (pedido.getStatus() == null || pedido.getStatus().isBlank()) pedido.setStatus("PENDENTE");
        return repository.save(pedido);
    }

    @Override
    public List<Pedido> listarTodos() { return repository.findAll(); }

    @Override
    public Pedido buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado: " + id));
    }

    @Override
    @Transactional
    public Pedido atualizar(Integer id, Pedido pedido) {
        buscarPorId(id);
        validarEAssociar(pedido);
        pedido.setIdPedido(id);
        if (pedido.getDataPedido() == null) pedido.setDataPedido(LocalDate.now());
        if (pedido.getValorTotal() == null) pedido.setValorTotal(BigDecimal.ZERO);
        if (pedido.getStatus() == null || pedido.getStatus().isBlank()) pedido.setStatus("PENDENTE");
        return repository.save(pedido);
    }

    @Override
    public void excluir(Integer id) { repository.delete(buscarPorId(id)); }

    private void validarEAssociar(Pedido pedido) {
        if (pedido.getCliente() == null || pedido.getCliente().getIdCliente() == null
                || pedido.getEndereco() == null || pedido.getEndereco().getIdEndereco() == null) {
            throw new RegraNegocioException("Informe os IDs do cliente e do endereço do pedido.");
        }
        Cliente cliente = clienteRepository.findById(pedido.getCliente().getIdCliente())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado."));
        Endereco endereco = enderecoRepository.findById(pedido.getEndereco().getIdEndereco())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Endereço não encontrado."));
        if (!endereco.getCliente().getIdCliente().equals(cliente.getIdCliente())) {
            throw new RegraNegocioException("O endereço informado não pertence ao cliente do pedido.");
        }
        pedido.setCliente(cliente);
        pedido.setEndereco(endereco);
    }
}
