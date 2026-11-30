package com.madoutfits.backend.service;

import com.madoutfits.backend.entity.TamanhosProduto;
import com.madoutfits.backend.repository.TamanhosProdutoRepository;
import com.madoutfits.backend.exception.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TamanhosProdutoService implements CrudService<TamanhosProduto> {

    private final TamanhosProdutoRepository repository;

    public TamanhosProdutoService(TamanhosProdutoRepository repository) {
        this.repository = repository;
    }

    @Override
    public TamanhosProduto salvar(TamanhosProduto entidade) {
        return repository.save(entidade);
    }

    @Override
    public List<TamanhosProduto> listarTodos() {
        return repository.findAll();
    }

    @Override
    public TamanhosProduto buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("TamanhosProduto não encontrado(a) com o ID: " + id));
    }

    @Override
    public TamanhosProduto atualizar(Integer id, TamanhosProduto entidade) {
        buscarPorId(id);
        entidade.setIdTamanho(id);
        return repository.save(entidade);
    }

    @Override
    public void excluir(Integer id) {
        TamanhosProduto existente = buscarPorId(id);
        repository.delete(existente);
    }
}
