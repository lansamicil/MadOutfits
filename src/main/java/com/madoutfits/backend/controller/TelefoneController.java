package com.madoutfits.backend.controller;

import com.madoutfits.backend.entity.Telefone;
import com.madoutfits.backend.service.CrudService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/telefones")
public class TelefoneController {

    private final CrudService<Telefone> service;

    public TelefoneController(CrudService<Telefone> service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Telefone> salvar(@Valid @RequestBody Telefone telefone) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(telefone));
    }

    @GetMapping
    public ResponseEntity<List<Telefone>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Telefone> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Telefone> atualizar(
            @PathVariable Integer id, @Valid @RequestBody Telefone telefone) {
        return ResponseEntity.ok(service.atualizar(id, telefone));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
