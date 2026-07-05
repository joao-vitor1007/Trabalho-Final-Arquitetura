package com.trabalho.senai.controller;

import com.trabalho.senai.model.Artista;
import com.trabalho.senai.service.ArtistaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artistas")
public class ArtistaController {

    private final ArtistaService service;

    public ArtistaController(ArtistaService service) {
        this.service = service;
    }

    @PostMapping("/criarArtista")
    public ResponseEntity<Artista> create(@RequestBody Artista entity) {
        return new ResponseEntity<>(service.create(entity), HttpStatus.CREATED);
    }

    @GetMapping("/lsitarTodosArtistas")
    public ResponseEntity<List<Artista>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/listarArtista/{id}")
    public ResponseEntity<Artista> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/atualizarArtista/{id}")
    public ResponseEntity<Artista> update(@PathVariable Long id, @RequestBody Artista entity) {
        return ResponseEntity.ok(service.update(id, entity));
    }

    @DeleteMapping("/deletarArtista/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/atualizarCache/{id}/cache")
    public ResponseEntity<Artista> atualizarCache(@PathVariable Long id, @RequestBody Artista artistaDetails) {
        return ResponseEntity.ok(service.atualizarCache(id, artistaDetails));
    }
}
