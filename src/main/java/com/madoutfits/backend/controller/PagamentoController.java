package com.madoutfits.backend.controller;

import com.madoutfits.backend.entity.Pagamento;
import com.madoutfits.backend.service.CrudService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    private final CrudService<Pagamento> service;

    public PagamentoController(CrudService<Pagamento> service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Pagamento> salvar(@Valid @RequestBody Pagamento pagamento) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(pagamento));
    }

    @GetMapping
    public ResponseEntity<List<Pagamento>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pagamento> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pagamento> atualizar(
            @PathVariable Integer id, @Valid @RequestBody Pagamento pagamento) {
        return ResponseEntity.ok(service.atualizar(id, pagamento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
