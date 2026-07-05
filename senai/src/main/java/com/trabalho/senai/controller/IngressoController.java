package com.trabalho.senai.controller;

import com.trabalho.senai.model.Ingresso;
import com.trabalho.senai.service.IngressoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingressos")
public class IngressoController {

    private final IngressoService service;

    public IngressoController(IngressoService service) {
        this.service = service;
    }

    @PostMapping("/criarIngresso")
    public ResponseEntity<Ingresso> create(@RequestBody Ingresso entity) {
        return new ResponseEntity<>(service.create(entity), HttpStatus.CREATED);
    }

    @GetMapping("/listarTodosIngressos")
    public ResponseEntity<List<Ingresso>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/listarIngresso/{id}")
    public ResponseEntity<Ingresso> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/atualizarIngresso/{id}")
    public ResponseEntity<Ingresso> update(@PathVariable Long id, @RequestBody Ingresso entity) {
        return ResponseEntity.ok(service.update(id, entity));
    }

    @DeleteMapping("/deletarIngresso/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/encerrarVenda/{id}")
    public ResponseEntity<Ingresso> encerrarVenda(@PathVariable Long id) {
        return ResponseEntity.ok(service.encerrarVenda(id));
    }
}
