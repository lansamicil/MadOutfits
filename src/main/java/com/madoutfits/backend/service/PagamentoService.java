package com.madoutfits.backend.service;

import com.madoutfits.backend.entity.Pagamento;
import com.madoutfits.backend.repository.PagamentoRepository;
import com.madoutfits.backend.exception.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PagamentoService implements CrudService<Pagamento> {

    private final PagamentoRepository repository;

    public PagamentoService(PagamentoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Pagamento salvar(Pagamento entidade) {
        return repository.save(entidade);
    }

    @Override
    public List<Pagamento> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Pagamento buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pagamento não encontrado(a) com o ID: " + id));
    }

    @Override
    public Pagamento atualizar(Integer id, Pagamento entidade) {
        buscarPorId(id);
        entidade.setIdPagamento(id);
        return repository.save(entidade);
    }

    @Override
    public void excluir(Integer id) {
        Pagamento existente = buscarPorId(id);
        repository.delete(existente);
    }
}
