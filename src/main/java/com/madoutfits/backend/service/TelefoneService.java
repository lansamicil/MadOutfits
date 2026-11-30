package com.madoutfits.backend.service;

import com.madoutfits.backend.entity.Telefone;
import com.madoutfits.backend.repository.TelefoneRepository;
import com.madoutfits.backend.exception.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TelefoneService implements CrudService<Telefone> {

    private final TelefoneRepository repository;

    public TelefoneService(TelefoneRepository repository) {
        this.repository = repository;
    }

    @Override
    public Telefone salvar(Telefone entidade) {
        return repository.save(entidade);
    }

    @Override
    public List<Telefone> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Telefone buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Telefone não encontrado(a) com o ID: " + id));
    }

    @Override
    public Telefone atualizar(Integer id, Telefone entidade) {
        buscarPorId(id);
        entidade.setIdTelefone(id);
        return repository.save(entidade);
    }

    @Override
    public void excluir(Integer id) {
        Telefone existente = buscarPorId(id);
        repository.delete(existente);
    }
}
