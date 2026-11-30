package com.madoutfits.backend.service;

import com.madoutfits.backend.entity.SubCategoria;
import com.madoutfits.backend.repository.SubCategoriaRepository;
import com.madoutfits.backend.exception.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubCategoriaService implements CrudService<SubCategoria> {

    private final SubCategoriaRepository repository;

    public SubCategoriaService(SubCategoriaRepository repository) {
        this.repository = repository;
    }

    @Override
    public SubCategoria salvar(SubCategoria entidade) {
        return repository.save(entidade);
    }

    @Override
    public List<SubCategoria> listarTodos() {
        return repository.findAll();
    }

    @Override
    public SubCategoria buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("SubCategoria não encontrado(a) com o ID: " + id));
    }

    @Override
    public SubCategoria atualizar(Integer id, SubCategoria entidade) {
        buscarPorId(id);
        entidade.setIdSubCategoria(id);
        return repository.save(entidade);
    }

    @Override
    public void excluir(Integer id) {
        SubCategoria existente = buscarPorId(id);
        repository.delete(existente);
    }
}
