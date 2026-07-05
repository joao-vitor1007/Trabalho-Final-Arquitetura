package com.trabalho.senai.controller;

import com.trabalho.senai.model.Categoria;
import com.trabalho.senai.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @PostMapping("/criarCategoria")
    public ResponseEntity<Categoria> create(@RequestBody Categoria entity) {
        return new ResponseEntity<>(service.create(entity), HttpStatus.CREATED);
    }

    @GetMapping("/listarTodasCategoria")
    public ResponseEntity<List<Categoria>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/listarCategoria/{id}")
    public ResponseEntity<Categoria> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/atualizarCategoria/{id}")
    public ResponseEntity<Categoria> update(@PathVariable Long id, @RequestBody Categoria entity) {
        return ResponseEntity.ok(service.update(id, entity));
    }

    @DeleteMapping("/deletarCategoria/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/alterarStatus/{id}")  
    public ResponseEntity<Categoria> alterarStatus(@PathVariable Long id) {
        return ResponseEntity.ok(service.alterarStatus(id));
    }
}