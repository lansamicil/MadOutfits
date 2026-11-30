package com.madoutfits.backend.controller;

import com.madoutfits.backend.entity.ProdutoPorPedido;
import com.madoutfits.backend.service.CrudService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/itens-pedido")
public class ProdutoPorPedidoController {

    private final CrudService<ProdutoPorPedido> service;

    public ProdutoPorPedidoController(CrudService<ProdutoPorPedido> service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ProdutoPorPedido> salvar(@Valid @RequestBody ProdutoPorPedido produtoPorPedido) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(produtoPorPedido));
    }

    @GetMapping
    public ResponseEntity<List<ProdutoPorPedido>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoPorPedido> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoPorPedido> atualizar(
            @PathVariable Integer id, @Valid @RequestBody ProdutoPorPedido produtoPorPedido) {
        return ResponseEntity.ok(service.atualizar(id, produtoPorPedido));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
