package com.madoutfits.backend.service;

import com.madoutfits.backend.entity.Produto;
import com.madoutfits.backend.repository.ProdutoRepository;
import com.madoutfits.backend.exception.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService implements CrudService<Produto> {

    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Produto salvar(Produto entidade) {
        return repository.save(entidade);
    }

    @Override
    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Produto buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado(a) com o ID: " + id));
    }

    @Override
    public Produto atualizar(Integer id, Produto entidade) {
        buscarPorId(id);
        entidade.setIdProduto(id);
        return repository.save(entidade);
    }

    @Override
    public void excluir(Integer id) {
        Produto existente = buscarPorId(id);
        repository.delete(existente);
    }
}
