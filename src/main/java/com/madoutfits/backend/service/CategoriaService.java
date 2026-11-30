package com.madoutfits.backend.service;

import com.madoutfits.backend.entity.Categoria;
import com.madoutfits.backend.repository.CategoriaRepository;
import com.madoutfits.backend.exception.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaService implements CrudService<Categoria> {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Categoria salvar(Categoria entidade) {
        return repository.save(entidade);
    }

    @Override
    public List<Categoria> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Categoria buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrado(a) com o ID: " + id));
    }

    @Override
    public Categoria atualizar(Integer id, Categoria entidade) {
        buscarPorId(id);
        entidade.setIdCategoria(id);
        return repository.save(entidade);
    }

    @Override
    public void excluir(Integer id) {
        Categoria existente = buscarPorId(id);
        repository.delete(existente);
    }
}
