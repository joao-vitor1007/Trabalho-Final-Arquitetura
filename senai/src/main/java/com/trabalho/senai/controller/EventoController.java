package com.trabalho.senai.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.trabalho.senai.model.Evento;
import com.trabalho.senai.service.EventoService;

import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    private final EventoService service;

    public EventoController(EventoService service) {
        this.service = service;
    }

    @PostMapping("/criarEvento")
    public ResponseEntity<Evento> create(@Valid @RequestBody Evento entity) {
        return new ResponseEntity<>(service.create(entity), HttpStatus.CREATED);
    }

    @GetMapping("/listarTodosEvento")
    public ResponseEntity<List<Evento>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/listarEvento/{id}")
    public ResponseEntity<Evento> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/atualizarEvento/{id}")
    public ResponseEntity<Evento> update(@PathVariable Long id, @RequestBody Evento entity) {
        return ResponseEntity.ok(service.update(id, entity));
    }

    @DeleteMapping("/deletarEvento/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/encerrarEvento/{id}/encerrar")
    public ResponseEntity<Evento> encerrarEvento(@PathVariable Long id) {
        return ResponseEntity.ok(service.encerrarEvento(id));
    }
}