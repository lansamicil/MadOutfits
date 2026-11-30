package com.madoutfits.backend.controller;

import com.madoutfits.backend.entity.TamanhosProduto;
import com.madoutfits.backend.service.CrudService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tamanhos-produto")
public class TamanhosProdutoController {

    private final CrudService<TamanhosProduto> service;

    public TamanhosProdutoController(CrudService<TamanhosProduto> service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TamanhosProduto> salvar(@Valid @RequestBody TamanhosProduto tamanhosProduto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(tamanhosProduto));
    }

    @GetMapping
    public ResponseEntity<List<TamanhosProduto>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TamanhosProduto> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TamanhosProduto> atualizar(
            @PathVariable Integer id, @Valid @RequestBody TamanhosProduto tamanhosProduto) {
        return ResponseEntity.ok(service.atualizar(id, tamanhosProduto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
