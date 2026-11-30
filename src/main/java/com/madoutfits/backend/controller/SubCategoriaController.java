package com.madoutfits.backend.controller;

import com.madoutfits.backend.entity.SubCategoria;
import com.madoutfits.backend.service.CrudService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/subcategorias")
public class SubCategoriaController {

    private final CrudService<SubCategoria> service;

    public SubCategoriaController(CrudService<SubCategoria> service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<SubCategoria> salvar(@Valid @RequestBody SubCategoria subCategoria) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.salvar(subCategoria));
    }

    @GetMapping
    public ResponseEntity<List<SubCategoria>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubCategoria> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubCategoria> atualizar(
            @PathVariable Integer id, @Valid @RequestBody SubCategoria subCategoria) {
        return ResponseEntity.ok(service.atualizar(id, subCategoria));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Integer id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
