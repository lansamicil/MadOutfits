package com.madoutfits.backend.service;

import com.madoutfits.backend.entity.Endereco;
import com.madoutfits.backend.repository.EnderecoRepository;
import com.madoutfits.backend.exception.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EnderecoService implements CrudService<Endereco> {

    private final EnderecoRepository repository;

    public EnderecoService(EnderecoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Endereco salvar(Endereco entidade) {
        return repository.save(entidade);
    }

    @Override
    public List<Endereco> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Endereco buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Endereco não encontrado(a) com o ID: " + id));
    }

    @Override
    public Endereco atualizar(Integer id, Endereco entidade) {
        buscarPorId(id);
        entidade.setIdEndereco(id);
        return repository.save(entidade);
    }

    @Override
    public void excluir(Integer id) {
        Endereco existente = buscarPorId(id);
        repository.delete(existente);
    }
}
