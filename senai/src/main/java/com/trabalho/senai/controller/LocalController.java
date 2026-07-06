package com.trabalho.senai.controller;

import com.trabalho.senai.model.Local;
import com.trabalho.senai.service.LocalService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locais")
public class LocalController {

    private final LocalService service;

    public LocalController(LocalService service) {
        this.service = service;
    }

    @PostMapping("/criarLocal")
    public ResponseEntity<Local> create(@RequestBody Local entity) {
        return new ResponseEntity<>(service.create(entity), HttpStatus.CREATED);
    }

    @GetMapping("/listarTodosLocais")
    public ResponseEntity<List<Local>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/listarLocal/{id}")
    public ResponseEntity<Local> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/atualizarLocal/{id}")
    public ResponseEntity<Local> update(@PathVariable Long id, @RequestBody Local entity) {
        return ResponseEntity.ok(service.update(id, entity));
    }

    @DeleteMapping("/deletarLocal/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/bloquearLocal/{id}")
    public ResponseEntity<Local> bloquearLocal(@PathVariable Long id) {
        return ResponseEntity.ok(service.bloquearLocal(id));
    }
}