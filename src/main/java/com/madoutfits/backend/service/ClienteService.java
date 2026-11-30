package com.madoutfits.backend.service;

import com.madoutfits.backend.entity.Cliente;
import com.madoutfits.backend.repository.ClienteRepository;
import com.madoutfits.backend.exception.RecursoNaoEncontradoException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService implements CrudService<Cliente> {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    public Cliente salvar(Cliente entidade) {
        return repository.save(entidade);
    }

    @Override
    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    @Override
    public Cliente buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado(a) com o ID: " + id));
    }

    @Override
    public Cliente atualizar(Integer id, Cliente entidade) {
        buscarPorId(id);
        entidade.setIdCliente(id);
        return repository.save(entidade);
    }

    @Override
    public void excluir(Integer id) {
        Cliente existente = buscarPorId(id);
        repository.delete(existente);
    }
}
