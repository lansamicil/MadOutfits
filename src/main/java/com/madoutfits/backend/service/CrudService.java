package com.madoutfits.backend.service;

import java.util.List;

/** Contrato comum para as operações básicas de persistência. */
public interface CrudService<T> {
    T salvar(T entidade);
    List<T> listarTodos();
    T buscarPorId(Integer id);
    T atualizar(Integer id, T entidade);
    void excluir(Integer id);
}
