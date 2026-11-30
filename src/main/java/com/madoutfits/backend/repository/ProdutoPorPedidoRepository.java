package com.madoutfits.backend.repository;

import com.madoutfits.backend.entity.ProdutoPorPedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoPorPedidoRepository extends JpaRepository<ProdutoPorPedido, Integer> {

    List<ProdutoPorPedido> findByPedido_IdPedido(Integer idPedido);

}