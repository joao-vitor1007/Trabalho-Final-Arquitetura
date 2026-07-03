package com.trabalho.senai.service;


import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.trabalho.senai.model.Artista;
import com.trabalho.senai.repository.ArtistaRepository;

import java.util.List;

@Service
public class ArtistaService {

    private final ArtistaRepository repository;

    public ArtistaService(ArtistaRepository repository) {
        this.repository = repository;
    }

    public Artista create(Artista entity) {
        return repository.save(entity);
    }

    public List<Artista> findAll() {
        return repository.findAll();
    }

    public Artista findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Artista não encontrado com o ID: " + id));
    }

    public Artista update(Long id, Artista entityDetails) {
        Artista existing = findById(id);

        if (entityDetails.getNome() != null)
            existing.setNome(entityDetails.getNome());
        if (entityDetails.getBio() != null)
            existing.setBio(entityDetails.getBio());
        if (entityDetails.getGenero() != null)
            existing.setGenero(entityDetails.getGenero());
        if (entityDetails.getCache() != null)
            existing.setCache(entityDetails.getCache());

        return repository.save(existing);
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Impossível deletar. Artista não encontrado com o ID: " + id);
        }
        repository.deleteById(id);
    }

    public Artista atualizarCache(Long id, Artista artistaDetails) {
        Artista artista = findById(id);
        artista.setCache(artistaDetails.getCache());
        return repository.save(artista);
    }
}
